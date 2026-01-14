package com.example.bookhubexperimental2025.activity

// Create an Experimental project for Bookhub use commented code in that and replace it with non-commented code taught in the course

import android.os.Bundle
import android.view.MenuItem
import android.widget.FrameLayout
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.get
import androidx.drawerlayout.widget.DrawerLayout
import com.example.bookhubexperimental2025.R
import com.example.bookhubexperimental2025.fragment.AboutAppFragment
import com.example.bookhubexperimental2025.fragment.DashboardFragment
import com.example.bookhubexperimental2025.fragment.FavouritesFragment
import com.example.bookhubexperimental2025.fragment.ProfileFragment
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    lateinit var drawerLayout: DrawerLayout
    //lateinit var coordinatorLayout: CoordinatorLayout
    lateinit var toolbar: Toolbar
    lateinit var navigationView: NavigationView
    lateinit var frameLayout: FrameLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.coordinatorLayout/*appBar*/)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        drawerLayout = findViewById(R.id.drawerLayout)
        //coordinatorLayout = findViewById(R.id.coordinatorLayout)
        toolbar = findViewById(R.id.toolbar)
        navigationView = findViewById(R.id.navigationView)
        frameLayout = findViewById(R.id.frameLayout)

        openDashboard()

        setUpToolbar()      //First we need to setup the toolbar then we can place Toggle for opening the Drawer on ActionBar

        backPressed()


        val actionBarDrawerToggle = ActionBarDrawerToggle(this, drawerLayout,
            R.string.open_drawer,
            R.string.close_drawer
        )
        drawerLayout.addDrawerListener(actionBarDrawerToggle)
        actionBarDrawerToggle.syncState()


        //navigationView.setNavigationItemSelectedListener { p0 ->          //in Lambda function if we're getting any variable from it so we can change its name to any thing like here we change "it" to "p0" (parameter 0)
        navigationView.setNavigationItemSelectedListener(object : NavigationView.OnNavigationItemSelectedListener {
            override fun onNavigationItemSelected(p0: MenuItem): Boolean {

                p0.isCheckable = true
                p0.isChecked = true

                val frag = supportFragmentManager.beginTransaction()
                when (p0.itemId) {
                    R.id.dashboard -> {
                        frag.replace(R.id.frameLayout, DashboardFragment()).commit()
                        drawerLayout.close()
                    }
                    R.id.favourite -> {
                        frag.replace(R.id.frameLayout, FavouritesFragment()).addToBackStack("Favourites")
                            //setTransition(androidx.fragment.app.FragmentTransaction.TRANSIT_FRAGMENT_OPEN)        // to add transition/animation
                            .commit()
                        drawerLayout.closeDrawers()
                    }
                    R.id.profile -> {
                        frag.replace(R.id.frameLayout, ProfileFragment()).addToBackStack("Profile").commit()
                        drawerLayout.closeDrawers()
                    }
                    R.id.aboutApp -> {
                        frag.replace(R.id.frameLayout, AboutAppFragment()).addToBackStack("About App").commit()
                        drawerLayout.closeDrawers()
                    }
                }
                return true
            }
        })

    }

    fun setUpToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.apply {
            title = "Bookhub"                   // toolbar.title = "Title: Bookhub" // It won't work, but why?
            setHomeButtonEnabled(true)          // This line don't make any difference in the working of home button
            setDisplayHomeAsUpEnabled(true)
        }
    }

    private fun openDashboard() {

        val fragment = DashboardFragment()
        val transaction = supportFragmentManager.beginTransaction()
        transaction.apply {
            replace(R.id.frameLayout, fragment)         //If we replace R.id.frameLayout with android.R.id.content then the DashboardFragment will be replaced with android content i.e. current opened activity
            //addToBackStack("Dashboard")           //  It will add previous fragment which is placed in the place of frameLayout in backStack(after the commit method). When we press back button the fragment stored in backStack will replace the current fragment in display
            this.commit()                           // this keyword is optional here
        }
        supportActionBar?.title = "Dashboard"                   // toolbar.title = "Dashboard"

        /*println("added to ")
        *var id = Fragment()
        if (supportFragmentManager.findFragmentById(R.id.profile) != null) {
            id = supportFragmentManager.findFragmentById(R.id.profile)!!
        }*

        *supportFragmentManager.apply {
            for (fragment in fragments) {
                beginTransaction().remove(fragment).commit()
            }
            popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        }*

        *for (frag in supportFragmentManager.fragments) {
            supportFragmentManager.beginTransaction().remove(frag).commit()
        }*
        //supportFragmentManager.beginTransaction().replace(R.id.frameLayout, DashboardFragment()).addToBackStack("Dashboard").commit()       //.hide() and .remove()
        println("added to backstack")*/


        /*navigationView.menu.setGroupCheckable(0, true, true)
        navigationView.setCheckedItem(R.id.dashboard)*/

        //val dashboardMenuItem = navigationView.menu.getItem(R.id.dashboard)     // Here, "R.id.dashboard" won't gave any compile-time error but when we run the app it will crash, because getItem method requires index number of menu item(which is 0 for dashboard) not it's Id
        //val dashboardMenuItem = navigationView.menu.getItem(0)
        val dashboardMenuItem = navigationView.menu[0]                            // 0 refers to index zero in menu items which is dashboard menu item
        dashboardMenuItem.isCheckable = true                                      // Here these both methods works differently opposite to mentioned above
        dashboardMenuItem.isChecked = true              //dashboardMenuItem.setChecked(true)



    /*//Below codes are just for trying some random methods to make some use of it
        navigationView.setCheckedItem(R.id.dashboard)

        //val currentCheckedMenuItem = navigationView.menu[0]
        //navigationView.setCheckedItem(currentCheckedMenuItem)

        navigationView.menu.setGroupCheckable(1, true, true)*/

    }


    fun backPressed() {
        onBackPressedDispatcher.addCallback {
            //Toast.makeText(this@MainActivity,"Pressed Back Button", Toast.LENGTH_SHORT).show()
            drawerLayout.closeDrawers()
            val frag = supportFragmentManager.findFragmentById(R.id.frameLayout)
            when (frag) {
                !is DashboardFragment -> openDashboard()
                else -> finish()
            }
        }


        // Second method of doing that
        /*val onBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                //Toast.makeText(this@MainActivity, "Pressed Back", Toast.LENGTH_SHORT).show()
                val frag = supportFragmentManager.findFragmentById(R.id.frameLayout)
                when(frag) {
                    !is DashboardFragment -> openDashboard()
                    else -> finish()    //finishAffinity()
                }
            }
        }
        onBackPressedDispatcher.addCallback(this@MainActivity, onBackPressedCallback)*/

    }


// Old deprecated method for back press
    /*override fun onBackPressed() {
        val frag = supportFragmentManager.findFragmentById(R.id.frameLayout)    // It will find the fragment placed in frameLayout before calling the default action of back button "super.onBackPressed()"

        when(frag) {
            !is DashboardFragment -> openDashboard()    // If frameLayout does not hold DashboardFragment() the openDashboard() will be called else onBackPressed() will be called with default behaviour which is defined in from where this method is overridden.
            else -> super.onBackPressed()               // And the default behaviour of back button is to go back to the last activity.
        }
    }*/


    //This below method allows us add clickListener on the ActionBar
    override fun onOptionsItemSelected(item: MenuItem): Boolean {       //This is an overridden method from Activity class that's why we don't need to call it in onCreate method. It is being called by the instance/object of Activity class or by itself

        val id = item.itemId
        if (id == android.R.id.home) {      //Here, home(home button on actionBar) refers to hamburger icon
            drawerLayout.openDrawer(GravityCompat.START)
        }
        return super.onOptionsItemSelected(item)        //Why return keyword here with super keyword?
    }

}