package com.smarttoilet.app.data.repository;

import com.smarttoilet.app.data.remote.firebase.firestore.CleaningLogFirestoreSource;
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
public final class CleaningLogRepositoryImpl_Factory implements Factory<CleaningLogRepositoryImpl> {
  private final Provider<CleaningLogFirestoreSource> cleaningLogSourceProvider;

  public CleaningLogRepositoryImpl_Factory(
      Provider<CleaningLogFirestoreSource> cleaningLogSourceProvider) {
    this.cleaningLogSourceProvider = cleaningLogSourceProvider;
  }

  @Override
  public CleaningLogRepositoryImpl get() {
    return newInstance(cleaningLogSourceProvider.get());
  }

  public static CleaningLogRepositoryImpl_Factory create(
      Provider<CleaningLogFirestoreSource> cleaningLogSourceProvider) {
    return new CleaningLogRepositoryImpl_Factory(cleaningLogSourceProvider);
  }

  public static CleaningLogRepositoryImpl newInstance(
      CleaningLogFirestoreSource cleaningLogSource) {
    return new CleaningLogRepositoryImpl(cleaningLogSource);
  }
}
