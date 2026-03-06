package com.smarttoilet.app.di;

import com.smarttoilet.app.data.repository.*;
import com.smarttoilet.app.domain.repository.*;
import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

/**
 * Hilt module binding repository interfaces to their implementations.
 * Uses @Binds for efficient binding (no object creation overhead).
 */
@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\'J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fH\'J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0012H\'\u00a8\u0006\u0013"}, d2 = {"Lcom/smarttoilet/app/di/RepositoryModule;", "", "()V", "bindAlertRepository", "Lcom/smarttoilet/app/domain/repository/AlertRepository;", "impl", "Lcom/smarttoilet/app/data/repository/AlertRepositoryImpl;", "bindAuthRepository", "Lcom/smarttoilet/app/domain/repository/AuthRepository;", "Lcom/smarttoilet/app/data/repository/AuthRepositoryImpl;", "bindCleaningLogRepository", "Lcom/smarttoilet/app/domain/repository/CleaningLogRepository;", "Lcom/smarttoilet/app/data/repository/CleaningLogRepositoryImpl;", "bindReportRepository", "Lcom/smarttoilet/app/domain/repository/ReportRepository;", "Lcom/smarttoilet/app/data/repository/ReportRepositoryImpl;", "bindToiletRepository", "Lcom/smarttoilet/app/domain/repository/ToiletRepository;", "Lcom/smarttoilet/app/data/repository/ToiletRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class RepositoryModule {
    
    public RepositoryModule() {
        super();
    }
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.smarttoilet.app.domain.repository.AuthRepository bindAuthRepository(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.data.repository.AuthRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.smarttoilet.app.domain.repository.ToiletRepository bindToiletRepository(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.data.repository.ToiletRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.smarttoilet.app.domain.repository.AlertRepository bindAlertRepository(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.data.repository.AlertRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.smarttoilet.app.domain.repository.CleaningLogRepository bindCleaningLogRepository(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.data.repository.CleaningLogRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.smarttoilet.app.domain.repository.ReportRepository bindReportRepository(@org.jetbrains.annotations.NotNull()
    com.smarttoilet.app.data.repository.ReportRepositoryImpl impl);
}