@RunWith(Parameterized.class) // Aннотация для параметризованных тестов 1
public class CheckIsAdultTest {
	
  private final int age;
  private final boolean result;

  public CheckIsAdultTest(int age, boolean result) {
      this.age = age; // Инициализировала поля класса в конструкторе
      this.result = result;
  }

  @Parameterized.Parameters // Метод помечен аннотацией для параметров
  public static Object[][] getTextData() {
	return new Object[][] {
		{ 19, true},
        { 10, false},
        { 18, true}, // Массив с тестовыми данными и ожидаемым результатом
        {21, true},
    };
  }

  @Test
  public void checkIsAdultWhenAgeThenResult() {
	Program program = new Program();
        boolean isAdult = program.checkIsAdult(age); //Передала сюда возраст пользователя
        assertEquals("Неверный результат проверки совершеннолетия",result, isAdult );//Сравнила полученный и ожидаемый результаты
	}
}

//Тесты из предыдущей задачи тут объединила в один параметризованный тест.
Параметризованный тест checkIsAdultWhenAgeThenResult проверяет возраст из каждого класса эквивалентности.
В тест передается два аргумента: возраст и ожидаемый результат проверки. 1-true если больше 18, 2-false если 
меньше 18, 3-true если ровно 18, 4-true если больше 21включительно
