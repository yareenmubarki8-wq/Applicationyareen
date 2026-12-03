package y.mubarki.applicationyareen.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import y.mubarki.applicationyareen.Model.MyUserTable.MyUser;
import y.mubarki.applicationyareen.Model.mytasksTable.MyTask;
import y.mubarki.applicationyareen.repositories.TaskRepository;
import y.mubarki.applicationyareen.repositories.UserRepository;

public class SignInViewModel extends AndroidViewModel {
    public  UserRepository repository;
    public  LiveData<List<MyUser>> allUsers;

    public SignInViewModel(@NonNull Application application) {

        super(application);
        repository = new UserRepository(application);

    }

    public LiveData<MyUser> registerUser(MyUser user){ return repository.registerUser(user);}

    public LiveData<MyUser> login(String email, String password){ return repository.login(email, password);}
}