package com.mindmatrix.kashtakala.data.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bg\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\fH\'J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\'J\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\fH\'J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0012"}, d2 = {"Lcom/mindmatrix/kashtakala/data/db/EstimateDao;", "", "deleteById", "", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteEstimate", "estimate", "Lcom/mindmatrix/kashtakala/data/model/Estimate;", "(Lcom/mindmatrix/kashtakala/data/model/Estimate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllEstimates", "Lkotlinx/coroutines/flow/Flow;", "", "getCount", "getRecentEstimates", "insertEstimate", "", "app_debug"})
@androidx.room.Dao
public abstract interface EstimateDao {
    
    @androidx.room.Query(value = "SELECT * FROM estimates ORDER BY createdAt DESC")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.mindmatrix.kashtakala.data.model.Estimate>> getAllEstimates();
    
    @androidx.room.Query(value = "SELECT * FROM estimates ORDER BY createdAt DESC LIMIT 5")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.mindmatrix.kashtakala.data.model.Estimate>> getRecentEstimates();
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insertEstimate(@org.jetbrains.annotations.NotNull
    com.mindmatrix.kashtakala.data.model.Estimate estimate, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Delete
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteEstimate(@org.jetbrains.annotations.NotNull
    com.mindmatrix.kashtakala.data.model.Estimate estimate, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM estimates WHERE id = :id")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteById(int id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM estimates")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Integer> getCount();
}