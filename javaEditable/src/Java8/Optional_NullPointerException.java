package Java8;

import java.util.Optional;
//
//class User {
//    private String name;
//
//    public User(String name) {
//        this.name = name;
//    }
//
//    public Optional<String> getName() {
//        return Optional.ofNullable(name);
//    }
//}
//
//public class Optional_NullPointerException {
//	public static void main(String[] args) {
//		User user = new User(null);
//		System.out.println(user.getName().orElse("Default Name"));
//	}
//}
//
//public class Optional_NullPointerException{
//	public static void main(String[] args) {
//		Optional<String> optional = Optional.ofNullable(null);
//		System.out.println(optional.orElse("Sumit"));
//	}
//}


//Returning an entity from the database where the ID may not exist.
//class UserRepository{
//	public Optional<String> findById(int id){
//		return id == 1 ? Optional.of("Sumit") : Optional.empty();
//	}
//}
//
//public class Optional_NullPointerException{
//	public static void main(String[] args) {
//		UserRepository repository = new UserRepository();
//		
//		String user = repository.findById(1).orElse("User Not found");
//		System.out.println(user);
//	}
//}








