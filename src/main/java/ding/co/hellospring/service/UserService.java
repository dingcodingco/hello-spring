package ding.co.hellospring.service;

import ding.co.hellospring.dto.UserCreateRequest;
import ding.co.hellospring.exception.NameDuplicateException;
import ding.co.hellospring.exception.UserNotFoundException;
import ding.co.hellospring.model.Point;
import ding.co.hellospring.model.User;
import ding.co.hellospring.repository.PointRepository;
import ding.co.hellospring.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
//    1. 필드 주입
//    @Autowired // 👈 "스프링님, 여기에 넣어주세요!"
//    private UserRepository userRepository;

//    2. 수정자 주입
//    private UserRepository userRepository;
//
//    @Autowired
//    public void setUserRepository(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }

    //    3. 생성자 주입
    private final UserRepository userRepository;
    private final PointRepository pointRepository;

    @Transactional
    public User join(UserCreateRequest request) {
        User newUser = request.toEntity();
        // 중복 회원 검증
        validateDuplicateNameUser(newUser);
        User savedUser = userRepository.save(newUser);
        log.info("회원 저장 성공!!!");
        System.out.println("회원 저장 성공!!!");

        Point point = new Point(savedUser.getId(), 1000);
        pointRepository.save(point);
        log.info("회원 등록 성공!");
        return savedUser;
    }

    private void validateDuplicateNameUser(User user) {
        Optional<User> byName = userRepository.findByName(user.getName());
        if (byName.isPresent()) {
            log.warn("이름 중복 시도 감지 : {}", user.getName());
            throw new NameDuplicateException("이미 존재하는 회원입니다");
        }
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException("ID " + id + " 에 대한 사용자를 찾을 수가 없다.")
        );
    }

    public Page<User> findUsers(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

//   ApplicationContext 의 관점 :
//   UserService 를 빈으로 등록을 해야해.
//    그럴려면 UserService 생성해야 하는데, -> UserRepository 네?
//    어... 그러면 UserRepository 를 어디서 가져와야 겠네?
//    근데 나 지금 UserRepository 가 APplicationContext 에 있어.
//    아 그러면 new UserService(applicationContext.getBean(UserRepository::class))
}
