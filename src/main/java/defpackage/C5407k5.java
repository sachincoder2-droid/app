package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Base64;
import android.view.Surface;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.mac.internal.ChunkedAesCmacImpl;
import com.google.crypto.tink.mac.internal.ChunkedHmacImpl;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5407k5 implements PrimitiveConstructor.PrimitiveConstructionFunction, GK1, InterfaceC9407z10, FN, EN, InterfaceC5939m40, InterfaceC4442gU, FE2, InterfaceC6330nX1 {
    public static final /* synthetic */ int P = 0;
    public final /* synthetic */ int O;

    public /* synthetic */ C5407k5(int i) {
        this.O = i;
    }

    @Override // defpackage.GK1
    public void a(C1105Kp2 c1105Kp2) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(c1105Kp2.b.getWidth(), c1105Kp2.b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        c1105Kp2.b(surface, AbstractC3162bg3.b(), new C0206Bz(0, surface, surfaceTexture));
    }

    @Override // defpackage.FE2
    public Object apply(Object obj) {
        switch (this.O) {
            case 21:
                C2103Uf1 c2103Uf1 = (C2103Uf1) obj;
                c2103Uf1.getClass();
                DM1 dm1 = AbstractC8429vM1.a;
                dm1.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    dm1.a(c2103Uf1, byteArrayOutputStream);
                    break;
                } catch (IOException unused) {
                }
                return byteArrayOutputStream.toByteArray();
            case 22:
            default:
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            case 23:
                Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorRawQuery.moveToNext()) {
                        C7398rW2 c7398rW2A = C0674Gm.a();
                        c7398rW2A.R(cursorRawQuery.getString(1));
                        c7398rW2A.R = AbstractC3605dL1.b(cursorRawQuery.getInt(2));
                        String string = cursorRawQuery.getString(3);
                        c7398rW2A.Q = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(c7398rW2A.e());
                        break;
                    }
                    return arrayList;
                } finally {
                    cursorRawQuery.close();
                }
        }
    }

    @Override // defpackage.InterfaceC5939m40
    public float b(float f) {
        return f;
    }

    @Override // defpackage.FN
    public List c(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public Object constructPrimitive(Key key) {
        switch (this.O) {
            case 0:
                return new ChunkedAesCmacImpl((AesCmacKey) key);
            default:
                return new ChunkedHmacImpl((HmacKey) key);
        }
    }

    @Override // defpackage.InterfaceC9407z10
    public double d(double d) {
        double d2;
        switch (this.O) {
            case 4:
                double dPow = d < 0.0d ? -d : d;
                if (dPow >= 0.0031308049535603718d) {
                    dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
                    d2 = 0.9478672985781991d;
                } else {
                    d2 = 0.07739938080495357d;
                }
                return Math.copySign(dPow / d2, d);
            case 5:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            default:
                return d;
        }
    }

    public boolean e(TotalCaptureResult totalCaptureResult) {
        switch (this.O) {
            case 1:
                return C2277Vx.a(totalCaptureResult, false);
            default:
                return C2277Vx.a(totalCaptureResult, true);
        }
    }

    public String f(Context context) {
        switch (this.O) {
            case TYPE_SFIXED32_VALUE:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
            case 16:
                ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                return applicationInfo2 != null ? String.valueOf(applicationInfo2.minSdkVersion) : "";
            case TYPE_SINT32_VALUE:
                if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                    return "tv";
                }
                if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                    return "watch";
                }
                if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                    return "auto";
                }
                return context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
            default:
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                return installerPackageName != null ? FirebaseCommonRegistrar.a(installerPackageName) : "";
        }
    }

    public boolean g(C6298nP1 c6298nP1, C6298nP1 c6298nP2) {
        switch (this.O) {
            case 25:
                return c6298nP1.j(c6298nP2);
            default:
                return c6298nP2.a(c6298nP1.c());
        }
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        switch (this.O) {
            case 7:
                Set setE = c8890x5.e(C3345cN1.a(C2125Ul.class));
                C6666om0 c6666om0 = C6666om0.Q;
                if (c6666om0 == null) {
                    synchronized (C6666om0.class) {
                        try {
                            c6666om0 = C6666om0.Q;
                            if (c6666om0 == null) {
                                c6666om0 = new C6666om0(0);
                                C6666om0.Q = c6666om0;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return new NX(setE, c6666om0);
            case 9:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 10:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 11:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            case 12:
                C3061bJ0 c3061bJ0 = ExecutorsRegistrar.a;
                return EnumC8674wG2.O;
            case com.google.crypto.tink.subtle.Base64.Encoder.LINE_GROUPS /* 19 */:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(c8890x5);
            case 27:
                return TransportRegistrar.lambda$getComponents$0(c8890x5);
            default:
                return TransportRegistrar.lambda$getComponents$1(c8890x5);
        }
    }

    @Override // defpackage.InterfaceC4442gU
    public Object k(C8795wi3 c8795wi3) {
        switch (this.O) {
            case TYPE_UINT32_VALUE:
                return 403;
            default:
                return -1;
        }
    }
}
