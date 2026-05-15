package com.mindmatrix.kashtakala.ui.customer.estimator.estimator;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J>\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0016J>\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2 = {"Lcom/mindmatrix/kashtakala/ui/customer/estimator/estimator/EstimatorViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_estimateResult", "Landroidx/lifecycle/MutableLiveData;", "Lcom/mindmatrix/kashtakala/ui/customer/estimator/estimator/EstimateResult;", "_saveSuccess", "", "estimateResult", "Landroidx/lifecycle/LiveData;", "getEstimateResult", "()Landroidx/lifecycle/LiveData;", "repository", "Lcom/mindmatrix/kashtakala/data/repository/AppRepository;", "saveSuccess", "getSaveSuccess", "woodNames", "", "", "woodPricesPerCft", "", "calculate", "", "furnitureType", "lengthFt", "", "widthFt", "heightFt", "woodTypeName", "laborDays", "laborRatePerDay", "saveEstimate", "woodType", "laborRate", "app_debug"})
public final class EstimatorViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.mindmatrix.kashtakala.data.repository.AppRepository repository = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.MutableLiveData<com.mindmatrix.kashtakala.ui.customer.estimator.estimator.EstimateResult> _estimateResult = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<com.mindmatrix.kashtakala.ui.customer.estimator.estimator.EstimateResult> estimateResult = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _saveSuccess = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.lang.Boolean> saveSuccess = null;
    @org.jetbrains.annotations.NotNull
    private final java.util.List<java.lang.Integer> woodPricesPerCft = null;
    @org.jetbrains.annotations.NotNull
    private final java.util.List<java.lang.String> woodNames = null;
    
    public EstimatorViewModel(@org.jetbrains.annotations.NotNull
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<com.mindmatrix.kashtakala.ui.customer.estimator.estimator.EstimateResult> getEstimateResult() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.lang.Boolean> getSaveSuccess() {
        return null;
    }
    
    public final void calculate(@org.jetbrains.annotations.NotNull
    java.lang.String furnitureType, double lengthFt, double widthFt, double heightFt, @org.jetbrains.annotations.NotNull
    java.lang.String woodTypeName, int laborDays, int laborRatePerDay) {
    }
    
    public final void saveEstimate(@org.jetbrains.annotations.NotNull
    java.lang.String furnitureType, @org.jetbrains.annotations.NotNull
    java.lang.String woodType, double lengthFt, double widthFt, double heightFt, int laborDays, int laborRate) {
    }
}