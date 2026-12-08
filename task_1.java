@Test
public void checkIsAdultWhenAgeIsMoreThan18True() {
    Program program = new Program();
    boolean isAdult = program.checkIsAdult(19);
	assertEquals("Должно быть true если возраст больше 18", true, isAdult); 

}
//Метод checkIsAdult класса Program принимает в качестве аргумента возраст и 
возвращает true, если пользователю 18 лет или больше, и false, если пользователь младше 18 лет. 
Тест проверяет, что если пользователю больше 18 лет, то вернётся true.
