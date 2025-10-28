import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.manifest.data.Item
import com.example.manifest.data.ItemDao
import com.example.manifest.data.ManifestDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.jvm.Throws

@RunWith(AndroidJUnit4::class)
class ItemDaoTest {

    private lateinit var itemDao: ItemDao
    private lateinit var manifestDatabase: ManifestDatabase

    private var item1 = Item(1, "Guavas", 2.5, 5)
    private var item2 = Item(2, "Watermelon", 1.5, 3)

    private suspend fun addOneItemToDB(){
        itemDao.insert(item1)
    }

    private suspend fun addTwoItemsToDB(){
        itemDao.insert(item1)
        itemDao.insert(item2)
    }

    @Before
    fun createDB(){
        val context: Context = ApplicationProvider.getApplicationContext()
        //Using an in-memory database because the information stored here disappears
        //when the process is killed
        manifestDatabase = Room.inMemoryDatabaseBuilder(context, ManifestDatabase::class.java)
        //Allowing main thread queries just for testing
            .allowMainThreadQueries()
            .build()
        itemDao = manifestDatabase.itemDao()
    }

    @After
    fun closeDB(){
        manifestDatabase.close()
    }

    @Test
    @Throws(Exception::class)
    fun daoInsert_insertsItemIntoDB() = runBlocking {
        addOneItemToDB()
        val allItems = itemDao.getAllItems().first()
        assertEquals(allItems[0], item1)
    }

    @Test
    @Throws
    fun getAllItems_returnsAllItemsFromDB() = runBlocking {
        addTwoItemsToDB()
        val allItems = itemDao.getAllItems().first()
        assertEquals(allItems[0], item1)
        assertEquals(allItems[1], item2)
    }

    @Test
    @Throws(Exception::class)
    fun daoUpdateItems_updateItemsInDB() = runBlocking {
        addTwoItemsToDB()
        itemDao.update(Item(1, "Guavas", 15.0, 25))
        itemDao.update(Item(2, "Watermelon", 15.0, 25))

        val allItems = itemDao.getAllItems().first()
        assertEquals(allItems[0], Item(1, "Guavas", 15.0, 25))
        assertEquals(allItems[1], Item(2, "Watermelon", 15.0, 25))
    }

    @Test
    @Throws(Exception::class)
    fun daoDeleteItems_deletesAllItemsFromDB() = runBlocking {
        addTwoItemsToDB()
        itemDao.delete(item1)
        itemDao.delete(item2)

        val allItems = itemDao.getAllItems().first()
        assertTrue(allItems.isEmpty())
    }

    @Test
    @Throws(Exception::class)
    fun daoGetItem_returnsItemFromDB() = runBlocking {
        addOneItemToDB()

        val item = itemDao.getItem(1)
        assertEquals(item.first(), item1)

    }
}