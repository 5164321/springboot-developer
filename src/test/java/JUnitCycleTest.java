import org.junit.jupiter.api.*;

public class JUnitCycleTest {
    @BeforeEach // 테스트 케이스를 시작하기 전에 실행
    public void prepareEachTest() {
        System.out.println("각 테스트 전 준비 실행");
    }

    @AfterEach
    public void cleanEachTest() {
        System.out.println("각 테스트 후 설거지 실행");
    }

    @Test
    public void test1() {
        System.out.println("test1");
    }
    @Test
    public void test2() {
        System.out.println("test2");
    }
    @Test
    public void test3() {
        System.out.println("test3");
    }

    @BeforeAll
    static void prepareTotal() {
        System.out.println("모든 테스트 수행 전 ");
    }

    @AfterAll
    static void cleanTotal() {
        System.out.println("모든 테스트 수행 후 마지막 설거지 작업");
    }
}
