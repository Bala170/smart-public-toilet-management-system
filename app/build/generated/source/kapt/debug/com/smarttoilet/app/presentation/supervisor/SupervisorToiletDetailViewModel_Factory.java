package com.smarttoilet.app.presentation.supervisor;

import androidx.lifecycle.SavedStateHandle;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.CleaningLogRepository;
import com.smarttoilet.app.domain.repository.ToiletRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class SupervisorToiletDetailViewModel_Factory implements Factory<SupervisorToiletDetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<ToiletRepository> toiletRepositoryProvider;

  private final Provider<AlertRepository> alertRepositoryProvider;

  private final Provider<CleaningLogRepository> cleaningLogRepositoryProvider;

  public SupervisorToiletDetailViewModel_Factory(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ToiletRepository> toiletRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider,
      Provider<CleaningLogRepository> cleaningLogRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.toiletRepositoryProvider = toiletRepositoryProvider;
    this.alertRepositoryProvider = alertRepositoryProvider;
    this.cleaningLogRepositoryProvider = cleaningLogRepositoryProvider;
  }

  @Override
  public SupervisorToiletDetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), toiletRepositoryProvider.get(), alertRepositoryProvider.get(), cleaningLogRepositoryProvider.get());
  }

  public static SupervisorToiletDetailViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ToiletRepository> toiletRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider,
      Provider<CleaningLogRepository> cleaningLogRepositoryProvider) {
    return new SupervisorToiletDetailViewModel_Factory(savedStateHandleProvider, toiletRepositoryProvider, alertRepositoryProvider, cleaningLogRepositoryProvider);
  }

  public static SupervisorToiletDetailViewModel newInstance(SavedStateHandle savedStateHandle,
      ToiletRepository toiletRepository, AlertRepository alertRepository,
      CleaningLogRepository cleaningLogRepository) {
    return new SupervisorToiletDetailViewModel(savedStateHandle, toiletRepository, alertRepository, cleaningLogRepository);
  }
}
