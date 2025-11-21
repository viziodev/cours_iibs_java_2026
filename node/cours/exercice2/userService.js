import users from "./data.js";
class UserService{
     getAllUsers(){
         return users;
     }

     getUserById(id){
       return  users.find(user=> user.id==parseInt(id))
     }

     addUser(userData){
        const newUser={
            id:users.length+1,
            ...userData
        }
        users.push(newUser);
        return newUser;
     }

      updateUser(userData){
        const user=users.find(user=> user.id==parseInt(userData.id))
        if (user) {
          Object.assign(user,userData)
          return user;
        }
        return null;
     }

     deleteUser(id){
        const index=users.findIndex(user=> user.id==parseInt(id))
        if (index==-1)  return null
          const usersDelete= users.splice(index,1)
          return usersDelete[0];

     }
}
export default new UserService()