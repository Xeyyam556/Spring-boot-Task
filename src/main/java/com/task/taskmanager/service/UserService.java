    package com.task.taskmanager.service;

    import com.task.taskmanager.dto.request.AddUserRequestDto;
    import com.task.taskmanager.dto.request.ChangePasswordRequestDto;
    import com.task.taskmanager.dto.request.UpdateUserRequestDto;
    import com.task.taskmanager.dto.response.AllUserResponseDto;
    import com.task.taskmanager.dto.response.PageResponseDto;
    import com.task.taskmanager.dto.response.UserResponseDto;
    import com.task.taskmanager.entity.enums.UserEntity;
    import com.task.taskmanager.exception.InvalidChangePasswordException;
    import com.task.taskmanager.exception.UserAlreadyDeletedException;
    import com.task.taskmanager.exception.UserAlreadyExistsExcaption;
    import com.task.taskmanager.exception.UserNotFoundException;
    import com.task.taskmanager.mapper.UserMapper;
    import com.task.taskmanager.repository.UserRepository;
    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.PageRequest;
    import org.springframework.data.domain.Pageable;
    import org.springframework.data.domain.Sort;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.stereotype.Service;

    import java.util.List;
    import java.util.stream.Collectors;

    @Service
    public class UserService {
        private final UserRepository repository;
        private final UserMapper mapper;
        private final PasswordEncoder passwordEncoder;



        public UserService(UserRepository userRepository, UserMapper userConverter, PasswordEncoder passwordEncoder) {
            this.repository = userRepository;
            this.mapper = userConverter;
            this.passwordEncoder = passwordEncoder;
        }
        public void saveUser(AddUserRequestDto requestDto) {
            String username = requestDto.getUsername().trim().toLowerCase();
            String email = requestDto.getEmail().trim().toLowerCase();

            if(repository.existsByUsername(username)) {
                throw new UserAlreadyExistsExcaption("Username already exists");
            }

            if(repository.existsByEmail(email)) {
                throw new UserAlreadyExistsExcaption("Email already exists");
            }

            UserEntity entity = mapper.toEntityFromAddUsersRequestDto(requestDto);
            entity.setPassword(passwordEncoder.encode(requestDto.getPassword()));

            repository.save(entity);
        }

        private UserEntity getEntityById(Integer id) {
            return repository.findById(id).get();
        }

        public UserResponseDto getById(Integer id) {
            UserEntity entity = getEntityById(id);
            return mapper.toUserResponseDtoFromEntity(entity);
        }

        public PageResponseDto<AllUserResponseDto> getAll(
                int pageNumber,
                int pageSize
        ) {
            Pageable pageable = PageRequest.of(
                    pageNumber,
                    pageSize,
                    Sort.by(Sort.Direction.ASC, "id")
            );

            Page<UserEntity> all = repository.findAllByIsEnabledTrue(pageable);
            List<AllUserResponseDto> elements = all.getContent().stream()
                    .map(mapper::toAllUserResponseDtoFromEntity)
                    .collect(Collectors.toList());

            return new PageResponseDto<>(
                    elements,
                    all.getNumber(),
                    all.getSize(),
                    all.getTotalElements(),
                    all.getTotalPages(),
                    all.hasNext()
            );
        }

        public void updateUser(Integer id, UpdateUserRequestDto dto) {
            UserEntity entity = getEntityById(id);

            if(repository.existsByEmailAndIdNot(dto.getUsername(), id)) {
                throw new UserAlreadyExistsExcaption("Username already exists");
            }

            if(repository.existsByEmailAndIdNot(dto.getEmail(), id)) {
                throw new UserAlreadyExistsExcaption("Email already exists");
            }

            entity.setUsername(dto.getUsername());
            entity.setEmail(dto.getEmail());
            entity.setFirstName(dto.getFirstName());
            entity.setLastName(dto.getLastName());
        }

        public void deleteUser(Integer id) {
            UserEntity entity = getEntityById(id);

            if (!entity.isEnabled()) {
                throw new UserAlreadyDeletedException("User is already deleted with id: " + id);
            }

            entity.setEnabled(false);
        }
        public void deleteUserById(Integer id) {
            UserEntity entity = getEntityById(id);
            if(!entity.isEnabled()) {
                throw new UserAlreadyDeletedException("User already deleted");
            }

            entity.setEnabled(false);
            repository.save(entity);
        }

        public void activateUserById(Integer id) {
            UserEntity entity = repository.findById(id)
                    .orElseThrow(() -> new UserNotFoundException("User not found"));
            if(entity.isEnabled()) {
                throw new UserAlreadyExistsExcaption("User already active");
            }

            entity.setEnabled(true);
            repository.save(entity);
        }


        public void changePassword(Integer id, ChangePasswordRequestDto requestDto) {
            UserEntity entity = getUserEntityById(id);

            if(!entity.getPassword().equals(requestDto.getOldPassword())) {
                throw new InvalidChangePasswordException("Old password incorrect");
            }

            if(requestDto.getNewPassword().equals(entity.getPassword())) {
                throw new InvalidChangePasswordException("Old and new password can not be equal");
            }

            entity.setPassword(requestDto.getNewPassword());
            repository.save(entity);
        }

        public UserResponseDto getUserById(Integer id) {
            UserEntity entity = getUserEntityById(id);
            return mapper.toUserResponseDtoFromEntity(entity);
        }

        protected UserEntity getUserEntityById(Integer id) {
            return repository.findByIdAndIsEnabledTrue(id)
                    .orElseThrow(() -> new UserNotFoundException("User not found"));
        }

    }
