import userService from "./userService.js";
console.log(`Users :${JSON.stringify(userService.getAllUsers())}`);
console.log(`Users By Id :${JSON.stringify(userService.getUserById(1))}`);
console.log(`Create User :${JSON.stringify(userService.addUser({
       nom:"Wane1", 
        prenom:"Baila1",
        email:"douvewane85@gmail.com1"
}))}`
);

console.log(`Update User :${JSON.stringify(userService.updateUser({
       id:1,
       nom:"Wane1xxx", 
        prenom:"Baila1xxx",
        email:"douvewane85@gmail.com1xxx"
}))}`
);

console.log(`Delete User :${JSON.stringify(userService.deleteUser(1))}`);

console.log(`Users :${JSON.stringify(userService.getAllUsers())}`);

