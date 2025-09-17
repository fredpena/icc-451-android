package edu.pucmm.application;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import edu.pucmm.application.databinding.FragmentItemListBinding;
import edu.pucmm.application.list.ItemRecyclerViewAdapter;
import edu.pucmm.application.list.placeholder.PlaceholderContent;
import org.jetbrains.annotations.NotNull;

public class SecondActivity extends AppCompatActivity {


    //    private ActivitySecondBinding binding;
    private FragmentItemListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = FragmentItemListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        RecyclerView recyclerView = binding.list;

//        int orientation = getApplicationContext().getResources().getConfiguration().orientation;
//
//        if (orientation == Configuration.ORIENTATION_PORTRAIT) {
//            recyclerView.setLayoutManager(new LinearLayoutManager(this));
//        } else {
//            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
//        }
//
////        recyclerView.addItemDecoration(new DividerItemDecoration(recyclerView.getContext(), DividerItemDecoration.HORIZONTAL));
////        recyclerView.setLayoutManager(new LinearLayoutManager(this));
//        recyclerView.setAdapter(new ItemRecyclerViewAdapter(PlaceholderContent.ITEMS, new ItemRecyclerViewAdapter.OnItemClickListener() {
//            @Override
//            public void onItemClick(PlaceholderContent.PlaceholderItem item) {
//                Toast.makeText(SecondActivity.this, item.content, Toast.LENGTH_SHORT).show();
//            }
//        }));


//        binding.btnRequest.setOnClickListener(view -> requestPermissions());
//        binding.btnCheck.setOnClickListener(view -> checkPermissions());

    }


//    private final String[] REQUIRED_PERMISSIONS = new String[]{
//            Manifest.permission.CAMERA,
//            Manifest.permission.ACCESS_FINE_LOCATION
//    };
//
//    private void requestPermissions() {
//        List<String> missing = getMissingPermissions(this, getAllRequiredPermission());
//        if (missing.isEmpty()) {
//            Toast.makeText(SecondActivity.this, "Permissions granted", Toast.LENGTH_SHORT).show();
//        }
//
//        resultLauncher.launch(missing.toArray(new String[0]));
//    }
//
//    private final ActivityResultLauncher<String[]> resultLauncher =
//            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> {
//                List<String> permanentDenied = new ArrayList<>();
//                for (Map.Entry<String, Boolean> entry : result.entrySet()) {
//                    String permission = entry.getKey();
//                    Boolean granted = entry.getValue();
//
//                    if (!granted && isPermanentDenied(this, permission)) {
//                        permanentDenied.add(permission);
//                    }
//                }
//
//                if (!permanentDenied.isEmpty()) {
//                    new AlertDialog.Builder(this)
//                            .setTitle("Permission required")
//                            .setMessage("Permission denied permanent")
//                            .setPositiveButton("Go to setting", (d, btn) -> {
//                                Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", getPackageName(), null));
//                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                                startActivity(intent);
//                            })
//                            .setNegativeButton("Cancel", (d, btn) -> {
//                            })
//                            .show();
//                }
//
//            });
//
//    private void checkPermissions() {
//        boolean granted = hasAllPermission(this, getAllRequiredPermission());
//        if (granted) {
//            Toast.makeText(this, "Permission granted", Toast.LENGTH_SHORT).show();
//        } else {
//            List<String> missingPermissions = getMissingPermissions(this, getAllRequiredPermission());
//            Toast.makeText(this, "Permission denied: " + missingPermissions, Toast.LENGTH_SHORT).show();
//        }
//
//    }
//
//    private String[] getAllRequiredPermission() {
//        try {
//            return getPackageManager().getPackageInfo(getPackageName(), PackageManager.GET_PERMISSIONS)
//                    .requestedPermissions;
//        } catch (PackageManager.NameNotFoundException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    private List<String> getMissingPermissions(Context context, String... permissions) {
//        List<String> list = new ArrayList<>();
//        for (String permission : permissions) {
//            int hasPermission = ContextCompat.checkSelfPermission(context, permission);
//            if (hasPermission != PackageManager.PERMISSION_GRANTED) {
//                list.add(permission);
//            }
//        }
//
//        return list;
//    }
//
//
//    private boolean isPermanentDenied(Activity activity, String permission) {
//        int hasPermission = ContextCompat.checkSelfPermission(activity, permission);
//        if (hasPermission == PackageManager.PERMISSION_GRANTED) {
//            return false;
//        }
//        return !ActivityCompat.shouldShowRequestPermissionRationale(activity, permission);
//    }
//
//    private boolean hasAllPermission(Context context, String... permissions) {
//        for (String permission : permissions) {
//            int hasPermission = ContextCompat.checkSelfPermission(context, permission);
//            if (hasPermission != PackageManager.PERMISSION_GRANTED) {
//                return false;
//            }
//        }
//        return true;
//    }


}