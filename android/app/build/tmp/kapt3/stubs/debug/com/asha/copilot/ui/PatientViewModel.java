package com.asha.copilot.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000bR\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0019"}, d2 = {"Lcom/asha/copilot/ui/PatientViewModel;", "Landroidx/lifecycle/ViewModel;", "patientRepository", "Lcom/asha/copilot/data/repository/PatientRepository;", "visitRepository", "Lcom/asha/copilot/data/repository/VisitRepository;", "(Lcom/asha/copilot/data/repository/PatientRepository;Lcom/asha/copilot/data/repository/VisitRepository;)V", "_patient", "Landroidx/lifecycle/MutableLiveData;", "Lcom/asha/copilot/data/entity/Patient;", "_patientId", "", "patient", "Landroidx/lifecycle/LiveData;", "getPatient", "()Landroidx/lifecycle/LiveData;", "visits", "", "Lcom/asha/copilot/data/entity/Visit;", "getVisits", "setVisits", "(Landroidx/lifecycle/LiveData;)V", "loadPatient", "", "id", "app_debug"})
public final class PatientViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.asha.copilot.data.repository.PatientRepository patientRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.asha.copilot.data.repository.VisitRepository visitRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<com.asha.copilot.data.entity.Patient> _patient = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<com.asha.copilot.data.entity.Patient> patient = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _patientId = null;
    @org.jetbrains.annotations.NotNull()
    private androidx.lifecycle.LiveData<java.util.List<com.asha.copilot.data.entity.Visit>> visits;
    
    public PatientViewModel(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.repository.PatientRepository patientRepository, @org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.repository.VisitRepository visitRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.asha.copilot.data.entity.Patient> getPatient() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.asha.copilot.data.entity.Visit>> getVisits() {
        return null;
    }
    
    public final void setVisits(@org.jetbrains.annotations.NotNull()
    androidx.lifecycle.LiveData<java.util.List<com.asha.copilot.data.entity.Visit>> p0) {
    }
    
    public final void loadPatient(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
}