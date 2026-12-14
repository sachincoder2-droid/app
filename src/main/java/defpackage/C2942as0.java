package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.ScreenCapturePermissionActivity;
import java.io.File;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: as0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2942as0 {
    public volatile boolean a;
    public final Object b;

    public C2942as0() {
        this.b = new HashMap();
    }

    public synchronized void a() {
        this.a = false;
        ((HashMap) this.b).clear();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    public String b(Float f) {
        Object nu1;
        String str;
        C8711wQ c8711wQ = ((MayaForegroundService) this.b).R;
        Object obj = null;
        if (c8711wQ != null && c8711wQ.g()) {
            return null;
        }
        boolean z = this.a;
        EnumC4144fM1 enumC4144fM1 = EnumC4144fM1.P;
        EnumC4144fM1 enumC4144fM2 = EnumC4144fM1.Q;
        if (z) {
            GD0 gd0 = MayaForegroundService.T5;
            if (MayaForegroundService.D7 == null) {
                C5482kM1 c5482kM1 = C5482kM1.a;
                C4412gM1 c4412gM1 = C5482kM1.b;
                long jCurrentTimeMillis = System.currentTimeMillis();
                EnumC4144fM1 enumC4144fM3 = c4412gM1.a;
                if (enumC4144fM3 == enumC4144fM2) {
                    return "Permission ka dialog pehle se khula hai — 'Start now' pe tap kar do.";
                }
                if (enumC4144fM3 == enumC4144fM1 && jCurrentTimeMillis - c4412gM1.b < 4000) {
                    return "Permission ka dialog pehle se khula hai — 'Start now' pe tap kar do.";
                }
            }
        }
        this.a = false;
        GD0 gd1 = MayaForegroundService.T5;
        Intent intent = MayaForegroundService.D7;
        if (intent == null) {
            Intent intentAddFlags = new Intent(((MayaForegroundService) this.b).getApplicationContext(), (Class<?>) ScreenCapturePermissionActivity.class).addFlags(268435456);
            C5482kM1 c5482kM2 = C5482kM1.a;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C5482kM1.b = new C4412gM1(enumC4144fM1, jCurrentTimeMillis2, jCurrentTimeMillis2);
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            Object nu2 = UG2.a;
            if (mayaAccessibilityService2 != null) {
                try {
                    mayaAccessibilityService2.startActivity(intentAddFlags);
                    nu1 = nu2;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                str = (nu1 instanceof NU1) ^ true ? "a11y" : null;
                if (str == null) {
                    try {
                        ((MayaForegroundService) this.b).startActivity(intentAddFlags);
                    } catch (Throwable th2) {
                        nu2 = new NU1(th2);
                    }
                    if (!(nu2 instanceof NU1)) {
                        str = "service";
                    } else {
                        str = null;
                    }
                }
            } else {
                ((MayaForegroundService) this.b).startActivity(intentAddFlags);
                if (!(nu2 instanceof NU1)) {
                    str = "service";
                } else {
                    str = null;
                }
            }
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("SCREEN consent asked via=".concat(str == null ? "refused" : str));
            if (str == null) {
                C5482kM1.a.c(System.currentTimeMillis(), EnumC4144fM1.T, enumC4144fM1, enumC4144fM2);
            }
            this.a = true;
            MayaForegroundService mayaForegroundService = (MayaForegroundService) this.b;
            AbstractC5030if3.f(mayaForegroundService.O, null, 0, new Y61(this, mayaForegroundService, null), 3);
            return "Ek sec, screen dekhne ki permission maang rahi hoon — 'Start now' pe tap kar do.";
        }
        MayaForegroundService.D7 = null;
        try {
            MayaForegroundService.D3((MayaForegroundService) this.b, true, false, 0, false, 14);
            Context applicationContext = ((MayaForegroundService) this.b).getApplicationContext();
            MayaForegroundService mayaForegroundService2 = (MayaForegroundService) this.b;
            C8711wQ c8711wQ2 = new C8711wQ(applicationContext, new C2986b21(mayaForegroundService2, 18), new C11(mayaForegroundService2, 14));
            ((MayaForegroundService) this.b).R = c8711wQ2;
            boolean z2 = C5482kM1.c.get() > 0;
            float fFloatValue = f != null ? f.floatValue() : ((MayaForegroundService) this.b).V;
            int i = ((MayaForegroundService) this.b).W;
            if (!c8711wQ2.g()) {
                try {
                    MediaProjection mediaProjection = ((MediaProjectionManager) applicationContext.getSystemService("media_projection")).getMediaProjection(-1, intent);
                    if (mediaProjection != null) {
                        c8711wQ2.e = mediaProjection;
                        mediaProjection.registerCallback((NZ1) c8711wQ2.i, new Handler(Looper.getMainLooper()));
                        DisplayMetrics displayMetrics = applicationContext.getResources().getDisplayMetrics();
                        Point pointB = Cf3.b(applicationContext);
                        int i2 = pointB.x;
                        int i3 = pointB.y;
                        double d = 768;
                        int iMax = Math.max(i2, i3);
                        if (iMax < 1) {
                            iMax = 1;
                        }
                        double d2 = d / ((double) iMax);
                        int iRound = i2 >= Math.max(i2, i3) ? 768 : (int) Math.round(((double) i2) * d2);
                        if (iRound < 2) {
                            iRound = 2;
                        }
                        int i4 = (iRound / 2) * 2;
                        int iRound2 = i3 >= Math.max(i2, i3) ? 768 : (int) Math.round(((double) i3) * d2);
                        if (iRound2 < 2) {
                            iRound2 = 2;
                        }
                        int i5 = (iRound2 / 2) * 2;
                        C8711wQ.j = i4;
                        C8711wQ.k = i5;
                        ImageReader imageReaderNewInstance = ImageReader.newInstance(i4, i5, 1, 2);
                        c8711wQ2.g = imageReaderNewInstance;
                        c8711wQ2.f = mediaProjection.createVirtualDisplay("maya-screen", i4, i5, displayMetrics.densityDpi, 16, imageReaderNewInstance.getSurface(), null, null);
                        float fH = AbstractC9316yf3.h(fFloatValue, 0.25f, 2.0f);
                        C8711wQ.l = true;
                        C3639dU c3639dU = (C3639dU) c8711wQ2.d;
                        OZ1 oz1 = new OZ1(c8711wQ2, imageReaderNewInstance, i4, i5, i, fH, null);
                        obj = null;
                        c8711wQ2.h = AbstractC5030if3.f(c3639dU, null, 0, oz1, 3);
                    }
                } catch (Exception unused) {
                    c8711wQ2.m();
                }
                ((MayaForegroundService) this.b).R = null;
                return "Screen capture start nahi ho paya — phir se 'Start now' pe tap karne ke liye permission maang rahi hoon.";
            }
            C2544Yl2 c2544Yl2 = MayaForegroundService.R6;
            Boolean bool = Boolean.TRUE;
            c2544Yl2.getClass();
            c2544Yl2.j(obj, bool);
            if (!z2) {
                E03.e(((MayaForegroundService) this.b).e4, "start_screen_share", new JSONObject(), true, null, null, 112);
            }
            return null;
        } catch (Exception e) {
            File file2 = AbstractC3806e6.a;
            PU1.f("SERVICE projection foreground promotion failed: ", e.getMessage());
            return "Screen share start nahi ho paya — Maya ko background me chalne ki permission chahiye. Settings me se allow kar do.";
        }
    }

    public void c() {
        C8711wQ c8711wQ = ((MayaForegroundService) this.b).R;
        if (c8711wQ != null) {
            c8711wQ.m();
        }
        MayaForegroundService mayaForegroundService = (MayaForegroundService) this.b;
        mayaForegroundService.R = null;
        mayaForegroundService.S = null;
        C2544Yl2 c2544Yl2 = MayaForegroundService.R6;
        Boolean bool = Boolean.FALSE;
        c2544Yl2.getClass();
        c2544Yl2.j(null, bool);
        ((MayaForegroundService) this.b).X = false;
        if (((MayaForegroundService) this.b).j1) {
            ((MayaForegroundService) this.b).L3();
        }
    }

    public C2942as0(MayaForegroundService mayaForegroundService) {
        this.b = mayaForegroundService;
    }
}
