import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    
    private lateinit var notificationHelper: NotificationHelper
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Initialize notification helper
        notificationHelper = NotificationHelper(this)
        
        // Set up button click listeners
        findViewById<Button>(R.id.btnSeminar).setOnClickListener {
            showNotification("Seminar Alert", "New seminar on AI scheduled for tomorrow", 1)
        }
        
        findViewById<Button>(R.id.btnExam).setOnClickListener {
            showNotification("Exam Alert", "Final exams schedule has been released", 2)
        }
        
        findViewById<Button>(R.id.btnFest).setOnClickListener {
            showNotification("Fest Alert", "Annual college fest starts next week!", 3)
        }
        
        findViewById<Button>(R.id.btnNotice).setOnClickListener {
            showNotification("Important Notice", "College will remain closed tomorrow", 4)
        }
    }
    
    private fun showNotification(title: String, message: String, id: Int) {
        notificationHelper.showNotification(title, message, id)
        Toast.makeText(this, "Notification sent: $title", Toast.LENGTH_SHORT).show()
    }
}