    package com.example.studentproject.view

    import android.os.Bundle
    import androidx.fragment.app.Fragment
    import android.view.LayoutInflater
    import android.view.View
    import android.view.ViewGroup
    import androidx.lifecycle.Observer
    import androidx.lifecycle.ViewModelProvider
    import androidx.recyclerview.widget.LinearLayoutManager
    import com.example.studentproject.R
    import com.example.studentproject.databinding.FragmentStudentListBinding
    import com.example.studentproject.viewmodel.ListViewModel

    class StudentListFragment : Fragment() {
        private lateinit var viewModel: ListViewModel
        private val studentListAdapter  = StudentListAdapter(arrayListOf())
        private lateinit var binding: FragmentStudentListBinding

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)

        }

        override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View? {
            binding = FragmentStudentListBinding.inflate(inflater,container, false)
            return binding.root
        }

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)
            viewModel = ViewModelProvider(this).get(ListViewModel::class.java)
            viewModel.refresh()

            binding.recViewStudent.layoutManager = LinearLayoutManager(context)
            binding.recViewStudent.adapter = studentListAdapter

            binding.refreshLayout.setOnRefreshListener {
                // 3 ini gak usahhh
                // binding.recViewStudent.visibility = View.GONE 
                // binding.txtError.visibility = View.GONE
                // binding.progressLoad.visibility = View.VISIBLE
                viewModel.refresh()
                // ini mematikan progress bar atau di matikan dan better dipindah dibagian fun oooberserve
                // binding.refreshLayout.isRefreshing = false
            }

            observeViewModel()
        }

        fun observeViewModel() {
            // subscribe atau observe array list
            viewModel.studentsLD.observe(viewLifecycleOwner, Observer {
                studentListAdapter.updateStudentList(it)
                binding.refreshLayout.isRefreshing = false
            })

            viewModel.studentLoadErrorLD.observe(viewLifecycleOwner, Observer {
                if(it == true) {
                    binding.txtError?.visibility = View.VISIBLE
                } else {
                    binding.txtError?.visibility = View.GONE
                }
            })

            viewModel.loadingLD.observe(viewLifecycleOwner, Observer {
                if(it == true) {
                    binding.recViewStudent.visibility = View.GONE
                    binding.progressLoad.visibility = View.VISIBLE
                } else {
                    binding.recViewStudent.visibility = View.VISIBLE
                    binding.progressLoad.visibility = View.GONE
                }
            })

        }
    }