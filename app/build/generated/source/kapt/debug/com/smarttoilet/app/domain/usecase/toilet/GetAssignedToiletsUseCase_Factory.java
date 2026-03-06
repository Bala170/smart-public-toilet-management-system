package com.smarttoilet.app.domain.usecase.toilet;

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
public final class GetAssignedToiletsUseCase_Factory implements Factory<GetAssignedToiletsUseCase> {
  private final Provider<ToiletRepository> toiletRepositoryProvider;

  public GetAssignedToiletsUseCase_Factory(Provider<ToiletRepository> toiletRepositoryProvider) {
    this.toiletRepositoryProvider = toiletRepositoryProvider;
  }

  @Override
  public GetAssignedToiletsUseCase get() {
    return newInstance(toiletRepositoryProvider.get());
  }

  public static GetAssignedToiletsUseCase_Factory create(
      Provider<ToiletRepository> toiletRepositoryProvider) {
    return new GetAssignedToiletsUseCase_Factory(toiletRepositoryProvider);
  }

  public static GetAssignedToiletsUseCase newInstance(ToiletRepository toiletRepository) {
    return new GetAssignedToiletsUseCase(toiletRepository);
  }
}
