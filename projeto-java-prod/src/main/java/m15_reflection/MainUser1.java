package m15_reflection;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MainUser1 {

	public static void main(String[] args) throws NoSuchFieldException, IllegalArgumentException,
			IllegalAccessException, InstantiationException, InvocationTargetException, NoSuchMethodException {

		Class<?> clazz = Usuario.class;
		Object obj = clazz.getDeclaredConstructor().newInstance();

		for (Method method : clazz.getDeclaredMethods()) {
			if (method.isAnnotationPresent(Executar.class)) {
				method.invoke(obj);
			}
		}

		/* validações de dados preenchidos */
		for (Field field : clazz.getDeclaredFields()) {
			
			field.setAccessible(true);
			
			if (field.get(obj) == null) {
				System.out.println("O campo " + field.getName() + " não foi preenchido");
			}
		}

	}

}
