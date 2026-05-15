package com.mindmatrix.kashtakala.ui.customer.home.home;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/mindmatrix/kashtakala/ui/customer/home/home/HomeViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "recentEstimates", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/mindmatrix/kashtakala/data/model/Estimate;", "getRecentEstimates", "()Lkotlinx/coroutines/flow/Flow;", "repository", "Lcom/mindmatrix/kashtakala/data/repository/AppRepository;", "deleteEstimate", "", "estimate", "app_debug"})
public final class HomeViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.mindmatrix.kashtakala.data.repository.AppRepository repository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.mindmatrix.kashtakala.data.model.Estimate>> recentEstimates = null;
    
    public HomeViewModel(@org.jetbrains.annotations.NotNull
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.mindmatrix.kashtakala.data.model.Estimate>> getRecentEstimates() {
        return null;
    }
    
    public final void deleteEstimate(@org.jetbrains.annotations.NotNull
    com.mindmatrix.kashtakala.data.model.Estimate estimate) {
    }
}