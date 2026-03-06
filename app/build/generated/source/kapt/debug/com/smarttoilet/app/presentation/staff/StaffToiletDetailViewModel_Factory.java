package com.smarttoilet.app.presentation.staff;

import androidx.lifecycle.SavedStateHandle;
import com.smarttoilet.app.domain.repository.AlertRepository;
import com.smarttoilet.app.domain.repository.AuthRepository;
import com.smarttoilet.app.domain.repository.CleaningLogRepository;
import com.smarttoilet.app.domain.repository.ToiletRepository;
import com.smarttoilet.app.domain.usecase.cleaning.MarkAsCleanedUseCase;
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
public final class StaffToiletDetailViewModel_Factory implements Factory<StaffToiletDetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<ToiletRepository> toiletRepositoryProvider;

  private final Provider<AlertRepository> alertRepositoryProvider;

  private final Provider<CleaningLogRepository> cleaningLogRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<MarkAsCleanedUseCase> markAsCleanedUseCaseProvider;

  public StaffToiletDetailViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ToiletRepository> toiletRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider,
      Provider<CleaningLogRepository> cleaningLogRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<MarkAsCleanedUseCase> markAsCleanedUseCaseProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.toiletRepositoryProvider = toiletRepositoryProvider;
    this.alertRepositoryProvider = alertRepositoryProvider;
    this.cleaningLogRepositoryProvider = cleaningLogRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.markAsCleanedUseCaseProvider = markAsCleanedUseCaseProvider;
  }

  @Override
  public StaffToiletDetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), toiletRepositoryProvider.get(), alertRepositoryProvider.get(), cleaningLogRepositoryProvider.get(), authRepositoryProvider.get(), markAsCleanedUseCaseProvider.get());
  }

  public static StaffToiletDetailViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ToiletRepository> toiletRepositoryProvider,
      Provider<AlertRepository> alertRepositoryProvider,
      Provider<CleaningLogRepository> cleaningLogRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<MarkAsCleanedUseCase> markAsCleanedUseCaseProvider) {
    return new StaffToiletDetailViewModel_Factory(savedStateHandleProvider, toiletRepositoryProvider, alertRepositoryProvider, cleaningLogRepositoryProvider, authRepositoryProvider, markAsCleanedUseCaseProvider);
  }

  public static StaffToiletDetailViewModel newInstance(SavedStateHandle savedStateHandle,
      ToiletRepository toiletRepository, AlertRepository alertRepository,
      CleaningLogRepository cleaningLogRepository, AuthRepository authRepository,
      MarkAsCleanedUseCase markAsCleanedUseCase) {
    return new StaffToiletDetailViewModel(savedStateHandle, toiletRepository, alertRepository, cleaningLogRepository, authRepository, markAsCleanedUseCase);
  }
}
