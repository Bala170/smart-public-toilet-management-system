package com.smarttoilet.app.data.repository;

import com.smarttoilet.app.data.remote.firebase.firestore.AlertFirestoreSource;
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
public final class AlertRepositoryImpl_Factory implements Factory<AlertRepositoryImpl> {
  private final Provider<AlertFirestoreSource> alertSourceProvider;

  public AlertRepositoryImpl_Factory(Provider<AlertFirestoreSource> alertSourceProvider) {
    this.alertSourceProvider = alertSourceProvider;
  }

  @Override
  public AlertRepositoryImpl get() {
    return newInstance(alertSourceProvider.get());
  }

  public static AlertRepositoryImpl_Factory create(
      Provider<AlertFirestoreSource> alertSourceProvider) {
    return new AlertRepositoryImpl_Factory(alertSourceProvider);
  }

  public static AlertRepositoryImpl newInstance(AlertFirestoreSource alertSource) {
    return new AlertRepositoryImpl(alertSource);
  }
}
