package com.smarttoilet.app.domain.usecase.hygiene;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class CalculateHygieneScoreUseCase_Factory implements Factory<CalculateHygieneScoreUseCase> {
  @Override
  public CalculateHygieneScoreUseCase get() {
    return newInstance();
  }

  public static CalculateHygieneScoreUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CalculateHygieneScoreUseCase newInstance() {
    return new CalculateHygieneScoreUseCase();
  }

  private static final class InstanceHolder {
    private static final CalculateHygieneScoreUseCase_Factory INSTANCE = new CalculateHygieneScoreUseCase_Factory();
  }
}
