package com.example.myapplication

/*import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication.databinding.FragmentPost3Binding
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PostFragment3 : Fragment() {
    private var _binding: FragmentPost3Binding? = null
    private val binding get() = _binding!!
    private var currentPost: Post? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPost3Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Safe click listener — will only create JSON if currentPost is loaded
        binding.btnJsonHandler.setOnClickListener {
            val post = currentPost
            if (post == null) {
                binding.textBody.text = "No post loaded yet."
                return@setOnClickListener
            }
            val jsonString = Gson().toJson(post)
            val intent = Intent(requireContext(), JsonDisplay::class.java)
            intent.putExtra("post_json", jsonString)
            startActivity(intent)
        }

        // Fetch using Retrofit
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val posts = RetrofitClient.api.getPostByUserAndId(1, 5)
                if (posts.isNotEmpty()) {
                    currentPost = posts[0]
                    withContext(Dispatchers.Main) {
                        val post = currentPost!!
                        binding.textUserId.text = post.userId.toString()
                        binding.textPostId.text = post.id.toString()
                        binding.textBody.text = post.body
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        binding.textBody.text = "No post found."
                    }
                }
            } catch (e: Exception) {
                Log.e("PostFragment3", "fetch error", e)
                withContext(Dispatchers.Main) {
                    binding.textBody.text = "Failed: ${e.message}"
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
*/
