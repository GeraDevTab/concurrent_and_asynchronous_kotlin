suspend fun processUser(credentials: Credentials) {
    val user = authenticate(credentials)
    val data = loadUserData(user)
    val profilePicture = loadImage(data.imageID)

}

suspend fun authentucate(c: Credentials): User {

}

suspend fun loadUserData(u: User): Data {

}

suspend fn loadImage(id: Int): Image {

}