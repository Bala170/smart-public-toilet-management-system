package com.smarttoilet.app.data.repository;

import com.google.firebase.firestore.FirebaseFirestore;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.CleaningLogRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class ReportRepositoryImpl_Factory implements Factory<ReportRepositoryImpl> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<CleaningLogRepository> cleaningLogRepositoryProvider;

  private final Provider<AlertRepository> alertRepositoryProvider;

  public ReportRepositoryImpl_Factory(Provider<FirebaseFirestore> firestoreProvider,
      Provider<CleaningLogRepository> cleaningLogRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider) {
    this.firestoreProvider = firestoreProvider;
    this.cleaningLogRepositoryProvider = cleaningLogRepositoryProvider;
    this.alertRepositoryProvider = alertRepositoryProvider;
  }

  @Override
  public ReportRepositoryImpl get() {
    return newInstance(firestoreProvider.get(), cleaningLogRepositoryProvider.get(), alertRepositoryProvider.get());
  }

  public static ReportRepositoryImpl_Factory create(Provider<FirebaseFirestore> firestoreProvider,
      Provider<CleaningLogRepository> cleaningLogRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider) {
    return new ReportRepositoryImpl_Factory(firestoreProvider, cleaningLogRepositoryProvider, alertRepositoryProvider);
  }

  public static ReportRepositoryImpl newInstance(FirebaseFirestore firestore,
      CleaningLogRepository cleaningLogRepository, AlertRepository alertRepository) {
    return new ReportRepositoryImpl(firestore, cleaningLogRepository, alertRepository);
  }
}
