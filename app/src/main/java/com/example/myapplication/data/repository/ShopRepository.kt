package com.example.myapplication
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ShopRepository @Inject constructor(
    private val carDao: CARDao,
    private val userDao: UserDao,
    private val cartDao: CartDao
) {
    // CAR operations
    fun getAllCARs(): Flow<List<CAR>> = carDao.getAllCARs()
    fun getCARById(carId: Int): Flow<CAR> = carDao.getCARById(carId)
    suspend fun insertCAR(car: CAR) = carDao.insertCAR(car)

    // User operations
    suspend fun getUser(email: String, password: String) = userDao.getUser(email, password)
    suspend fun insertUser(user: User) = userDao.insertUser(user)
    fun getUserById(userId: Int): Flow<User> = userDao.getUserById(userId)

    // Cart operations
    fun getCartItems(userId: Int): Flow<List<CartItem>> = cartDao.getCartItems(userId)
    suspend fun getCartItem(userId: Int, carId: Int) = cartDao.getCartItem(userId, carId)
    suspend fun addToCart(userId: Int, carId: Int) {
        val existingItem = cartDao.getCartItem(userId, carId)
        if (existingItem != null) {
            existingItem.quantity += 1
            cartDao.updateCartItem(existingItem)
        } else {
            cartDao.insertCartItem(CartItem(userId = userId, carId = carId))
        }
    }
    suspend fun removeFromCart(userId: Int, carId: Int) {
        val existingItem = cartDao.getCartItem(userId, carId)
        if (existingItem != null) {
            if (existingItem.quantity > 1) {
                existingItem.quantity -= 1
                cartDao.updateCartItem(existingItem)
            } else {
                cartDao.deleteCartItem(existingItem)
            }
        }
    }
    suspend fun deleteCartItem(cartItem: CartItem) = cartDao.deleteCartItem(cartItem)
    suspend fun clearCart(userId: Int) = cartDao.clearCart(userId)
    fun getCartItemCount(userId: Int): Flow<Int> = cartDao.getCartItemCount(userId)
    suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)
    }
}