import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;

public class Repository {

    private List<User> users = new ArrayList<>();

    public Repository() {
        this.users.add(new User("jose", "j@e"));
        this.users.add(new User("maria", "m@e"));
    }

    public Optional<User> findByEmail(String email) {

        User salida = null;

        // Buscar usuario por email
        Iterator<User> it = this.users.iterator();
        while (it.hasNext()) {
            User userAux = it.next();
            if (userAux.getEmail().equals(email)) {
                salida = userAux;
                break; // importante
            }
        }

        return Optional.ofNullable(salida);
    }
}