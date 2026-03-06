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
public final class ToiletFirestoreSource_Factory implements Factory<ToiletFirestoreSource> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  public ToiletFirestoreSource_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public ToiletFirestoreSource get() {
    return newInstance(firestoreProvider.get());
  }

  public static ToiletFirestoreSource_Factory create(
      Provider<FirebaseFirestore> firestoreProvider) {
    return new ToiletFirestoreSource_Factory(firestoreProvider);
  }

  public static ToiletFirestoreSource newInstance(FirebaseFirestore firestore) {
    return new ToiletFirestoreSource(firestore);
  }
}
