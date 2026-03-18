package edu.temple.dicethrow

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Only add fragments if this is the first creation (prevents duplicates on rotate)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .setReorderingAllowed(true)
                .add(R.id.fragmentContainerView, DieFragment.newInstance(6))  // Standard 6-sided die
                .add(R.id.fragmentContainerView2, DieFragment.newInstance(20)) // 20-sided die
                .commit()
        }

        // Set up the button to roll BOTH dice
        findViewById<Button>(R.id.rollDiceButton).setOnClickListener {

            // Find the first die and roll it
            (supportFragmentManager.findFragmentById(R.id.fragmentContainerView) as? DieFragment)?.throwDie()

            // Find the second die and roll it
            (supportFragmentManager.findFragmentById(R.id.fragmentContainerView2) as? DieFragment)?.throwDie()
        }
    }
}