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
public final class GetAllToiletsUseCase_Factory implements Factory<GetAllToiletsUseCase> {
  private final Provider<ToiletRepository> toiletRepositoryProvider;

  public GetAllToiletsUseCase_Factory(Provider<ToiletRepository> toiletRepositoryProvider) {
    this.toiletRepositoryProvider = toiletRepositoryProvider;
  }

  @Override
  public GetAllToiletsUseCase get() {
    return newInstance(toiletRepositoryProvider.get());
  }

  public static GetAllToiletsUseCase_Factory create(
      Provider<ToiletRepository> toiletRepositoryProvider) {
    return new GetAllToiletsUseCase_Factory(toiletRepositoryProvider);
  }

  public static GetAllToiletsUseCase newInstance(ToiletRepository toiletRepository) {
    return new GetAllToiletsUseCase(toiletRepository);
  }
}
