package com.example.bookhub.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.MenuItem
import android.widget.FrameLayout
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.example.bookhub.R
import com.example.bookhub.fragment.AboutAppFragment
import com.example.bookhub.fragment.DashboardFragment
import com.example.bookhub.fragment.FavoritesFragment
import com.example.bookhub.fragment.ProfileFragment
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    lateinit var drawerLayout: DrawerLayout
    lateinit var coordinatorLayout: CoordinatorLayout
    lateinit var toolbar: Toolbar
    lateinit var frameLayout: FrameLayout
    lateinit var navigationView: NavigationView
    //lateinit var a: Int
    //var v by Delegates.notNull<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //theme = R.style.Theme_BookHub
        setTheme(R.style.Theme_BookHub)
        setContentView(R.layout.activity_main)

        drawerLayout = findViewById(R.id.drawerLayout)
        coordinatorLayout = findViewById(R.id.coordinatorLayout)
        toolbar = findViewById(R.id.toolbar)
        frameLayout = findViewById(R.id.frameLayout)
        navigationView = findViewById(R.id.navigationView)

        var previousMenuItem: MenuItem? = null

        setUpToolbar()
        //toolbar.title = "New Toolbar"

        //supportFragmentManager.beginTransaction().replace(R.id.frameLayout, DashboardFragment()).commit()

    // To show the navigation drawer by swiping from left of the screen we added android:layout_gravity="start" in NavigationView in activity_main.xml file
    // (before making actionBar Home button functional or creating hamburger icon)

        val actionBarDrawerToggle = ActionBarDrawerToggle(  //actionBarDrawerToggle = Home Button = Hamburger icon
            this@MainActivity,
            drawerLayout,
            R.string.open_drawer,
            R.string.close_drawer
        )   // If we use any other string references here it won't affect the functionality of the actionBarDrawerToggle. The toggle will rotate like before.

        drawerLayout.addDrawerListener(actionBarDrawerToggle)   //It will add a click listener on actionBarDrawerToggle
        actionBarDrawerToggle.syncState()   //If we remove this syncState() line then it will show back arrow icon instead of hamburger icon

        /*supportFragmentManager.beginTransaction().replace(R.id.frameLayout, DashboardFragment()).commit()
        supportFragmentManager.beginTransaction()*//*.replace(R.id.dashboardFragment, DashboardFragment())*//*.addToBackStack("Dashboard").commit()
        supportActionBar?.title = "Dashboard"*/
        openDashboard()

        //setNavigationItemSelectedListener - to add clicks on the navigation view items(menu items)
        navigationView.setNavigationItemSelectedListener {      //Navigation View is also called Navigation Drawer

            if (previousMenuItem != null) {
                previousMenuItem?.isChecked = false  // previousMenuItem.setChecked(false)
            }
            it.isCheckable = true
            it.isChecked = true
            previousMenuItem = it

            when(it.itemId) {
                R.id.dashboard -> {
                    supportFragmentManager.beginTransaction() // supportFragmentManager = getSupportFragmentManager()
                        .replace(R.id.frameLayout, DashboardFragment())
                        //.addToBackStack("Dashboard") //@String/BackStackIssue
                        /* Here we are adding previous layout/fragment(not toolbar) from where
                        this DashboardFragment opened(i.e. frameLayout), into backStack before committing the transaction.
                        If we click Favourites then Dashboard then Profile, and then press back button so it will show Profile Fragment
                        and Favourite Fragment at a same time.(When we use only one BackStack in Dashboard Fragment and not in any other Fragment or any where else.) I Dont know why?
                        When we press back button it checks in the BackStack and somehow found Profile and Dashboard Fragment at the same time.
                        I think this is because after pressing the back button Profile Fragment is not replaced by Fragment stored in the BackStack
                        which is Favourite Fragment here but Profile Fragment is overlapped by Favourites Fragment.
                        *I think BackStack don't replace current Fragment with stored one but it add stored fragment in current Fragment if we are not on the fragment in which BackStack is declared.*/
                        .commit()
                    supportActionBar?.title = "Dashboard"
                    drawerLayout.closeDrawers() // .closeDrawers() = .close()
                }
                R.id.favourites -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.frameLayout, FavoritesFragment())
                        //.addToBackStack("Favourites")
                        .commit() //.apply({null})
                    supportActionBar?.title = "Favourites"
                    drawerLayout.closeDrawers()
                }
                R.id.profile -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.frameLayout, ProfileFragment())
                        //.addToBackStack("Profile")
                        .commit()
                    supportActionBar?.title = "Profile"
                    drawerLayout.closeDrawers()
                }
                R.id.about_app -> {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.frameLayout, AboutAppFragment())
                        //.addToBackStack("About App")
                        .commit()
                    supportActionBar?.title = "About App"
                    drawerLayout.closeDrawers()
                }
            }
            // drawerLayout.closeDrawers() // .closeDrawers() = .close()
            return@setNavigationItemSelectedListener true
        }

    }

    fun setUpToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Toolbar Title"
        supportActionBar?.setHomeButtonEnabled(true)        // Home Button is Back Arrow button where we place the actionBarDrawerToggle(hamburger icon)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        //supportActionBar?.setDefaultDisplayHomeAsUpEnabled(true)  //What is the use of that?

    }

    //onOptionsItemSelected function -  To add functionality/clicks on the ActionBar(here, in the Hamburger icon)
    override fun onOptionsItemSelected(item: MenuItem): Boolean {   // item = Home Button = actionBarDrawerToggle = Hamburger icon

        /*run {
            drawerLayout.openDrawer(GravityCompat.START)
        }*/
        val id = item.itemId        // Here item refers to actionBarDrawerToggle not an item of menu file (but it is of MenuItem type maybe because it acts like an item from menu file.)
        if (id == android.R.id.home) {
            drawerLayout.openDrawer(GravityCompat.START)    //It opens the drawer from the start using actionBarDrawerToggle
        }

        return super.onOptionsItemSelected(item)

    }

    fun openDashboard() {
        val fragment = DashboardFragment()
        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.frameLayout, fragment)
        transaction.commit()
        supportActionBar?.title = "Dashboard"
        navigationView.setCheckedItem(R.id.dashboard)
    }

    //onBackPressed() - To control back button
    @Deprecated("This method has been deprecated in favor of using the\n      {@link OnBackPressedDispatcher} via {@link #getOnBackPressedDispatcher()}.\n      The OnBackPressedDispatcher controls how back button events are dispatched\n      to one or more {@link OnBackPressedCallback} objects.")
    override fun onBackPressed() {

        if (drawerLayout.isDrawerOpen(navigationView)) {        //I figured out this if-else condition by myself, not taught in Internshala course
            drawerLayout.closeDrawers()
        } else {
            val frag = supportFragmentManager.findFragmentById(R.id.frameLayout)    //Here we are finding Fragment from frameLayout means Fragment which is set in the FrameLayout

            /*if (frag != DashboardFragment()) {    //When I'm using if-else statement if block works properly but onBackPressed won't work. But when I'm using 'when' statement it works perfectly. Why?
                openDashboard()
            } else {
                super.onBackPressed()
            }*/
            when (frag) {
                !is DashboardFragment -> openDashboard()
                else -> super.onBackPressed()
            }
        }

    }

}