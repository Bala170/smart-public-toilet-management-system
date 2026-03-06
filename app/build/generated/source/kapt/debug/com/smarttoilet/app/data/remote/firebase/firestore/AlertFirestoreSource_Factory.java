package com.smarttoilet.app.data.remote.firebase.firestore;

import com.google.firebase.firestore.FirebaseFirestore;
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
public final class AlertFirestoreSource_Factory implements Factory<AlertFirestoreSource> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  public AlertFirestoreSource_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public AlertFirestoreSource get() {
    return newInstance(firestoreProvider.get());
  }

  public static AlertFirestoreSource_Factory create(Provider<FirebaseFirestore> firestoreProvider) {
    return new AlertFirestoreSource_Factory(firestoreProvider);
  }

  public static AlertFirestoreSource newInstance(FirebaseFirestore firestore) {
    return new AlertFirestoreSource(firestore);
  }
}
