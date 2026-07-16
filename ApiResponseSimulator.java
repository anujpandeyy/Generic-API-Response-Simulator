class User{
    private final int id;
    private final String name;
    private final String email;

    public User(int id,String name,String email){
        this.id = id;
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString(){
        return "User{id="+id+", "+"name='"+name+'\''+", "+"email='"+email+'\''+"}";
    }

}

class ApiResponse<T>{
    private final int statusCode;
    private final boolean success;
    private final String message;
    private final T data;

    public ApiResponse(int statusCode, boolean success,String message,T data){
        this.statusCode = statusCode;
        this.success = success;
        this.message = message;
        this.data = data;
    }

    @Override
    public String toString(){
        return "ApiResponse{ statusCode="+statusCode+" "+HttpStatus.getMessage(statusCode)+", "+"success="+success+" "+"message="+message+","+'\''+"data="+data+"}";
    }

}

class HttpStatus{
    public static final int OK = 200;
    public static final int CREATED = 201;
    public static final int BAD_REQUEST = 400;
    public static final int NOT_FOUND = 404;
    public static final int INTERNAL_SERVER_ERROR = 500;
    public static String getMessage(int statusCode){
        switch(statusCode){   
            case OK:
                return "OK";
            case CREATED:
                return "Created";
            case BAD_REQUEST:
                return "Bad Request";
            case NOT_FOUND:
                return "Not Found";
            case INTERNAL_SERVER_ERROR:
                return "Internal Server Error";
            default:
                return "Unknown Status";
        }
    }
}

public class ApiResponseSimulator{
    public static void main(String[] args){
        User user = new User(0, null, null);
        User user2 = new User(1, "Anuj", "anuj@gmail.com");
        System.out.println(HttpStatus.getMessage(HttpStatus.OK));
        System.out.println(user2.toString());

        ApiResponse<User> apiResponse = new ApiResponse<>(HttpStatus.NOT_FOUND,false, "User Not Created", user);
        System.out.println(apiResponse);

        ApiResponse<String> loginResponse = new ApiResponse<>(HttpStatus.NOT_FOUND,false, "Login Failed", "Invalid Password");
        System.out.println(loginResponse);

        ApiResponse<User> apiResponse2 = new ApiResponse<>(HttpStatus.CREATED,true, "User Created", user2);
        System.out.println(apiResponse2);
    }
}