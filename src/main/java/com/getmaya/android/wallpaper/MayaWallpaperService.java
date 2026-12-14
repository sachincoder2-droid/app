package com.getmaya.android.wallpaper;

import android.service.wallpaper.WallpaperService;
import defpackage.AbstractC3806e6;
import defpackage.C2195Vc1;
import defpackage.C2544Yl2;
import defpackage.C3724dn;
import defpackage.U63;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/wallpaper/MayaWallpaperService;", "Landroid/service/wallpaper/WallpaperService;", "<init>", "()V", "Vc1", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MayaWallpaperService extends WallpaperService {
    public static volatile C3724dn O;
    public static final C2544Yl2 P;
    public static final C2544Yl2 Q;

    static {
        C2544Yl2 c2544Yl2A = U63.a(0);
        P = c2544Yl2A;
        Q = c2544Yl2A;
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        File file = AbstractC3806e6.a;
        AbstractC3806e6.b(getApplicationContext());
    }

    @Override // android.service.wallpaper.WallpaperService
    public final WallpaperService.Engine onCreateEngine() {
        return new C2195Vc1(this);
    }
}
