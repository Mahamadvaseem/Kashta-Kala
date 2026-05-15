package com.mindmatrix.kashtakala.ui.customer.portfolio.portfolio;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/mindmatrix/kashtakala/ui/customer/portfolio/portfolio/AddPortfolioActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/mindmatrix/kashtakala/databinding/ActivityAddPortfolioBinding;", "editItemId", "", "pickImageLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "selectedPhotoUri", "", "viewModel", "Lcom/mindmatrix/kashtakala/ui/customer/portfolio/portfolio/PortfolioViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "populateIfEditing", "setupDatePicker", "setupPhotoPicker", "setupSave", "Companion", "app_debug"})
public final class AddPortfolioActivity extends androidx.appcompat.app.AppCompatActivity {
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_ITEM_ID = "extra_item_id";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_PROJECT_NAME = "extra_project_name";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_CLIENT_NAME = "extra_client_name";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_DESCRIPTION = "extra_description";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_COST = "extra_cost";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_DATE = "extra_date";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_PHOTO_URI = "extra_photo_uri";
    private com.mindmatrix.kashtakala.databinding.ActivityAddPortfolioBinding binding;
    private com.mindmatrix.kashtakala.ui.customer.portfolio.portfolio.PortfolioViewModel viewModel;
    @org.jetbrains.annotations.Nullable
    private java.lang.String selectedPhotoUri;
    private int editItemId = -1;
    @org.jetbrains.annotations.NotNull
    private final androidx.activity.result.ActivityResultLauncher<android.content.Intent> pickImageLauncher = null;
    @org.jetbrains.annotations.NotNull
    public static final com.mindmatrix.kashtakala.ui.customer.portfolio.portfolio.AddPortfolioActivity.Companion Companion = null;
    
    public AddPortfolioActivity() {
        super();
    }
    
    @java.lang.Override
    protected void onCreate(@org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
    
    private final void populateIfEditing() {
    }
    
    private final void setupDatePicker() {
    }
    
    private final void setupPhotoPicker() {
    }
    
    private final void setupSave() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/mindmatrix/kashtakala/ui/customer/portfolio/portfolio/AddPortfolioActivity$Companion;", "", "()V", "EXTRA_CLIENT_NAME", "", "EXTRA_COST", "EXTRA_DATE", "EXTRA_DESCRIPTION", "EXTRA_ITEM_ID", "EXTRA_PHOTO_URI", "EXTRA_PROJECT_NAME", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}