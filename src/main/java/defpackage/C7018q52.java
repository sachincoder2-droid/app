package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: q52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7018q52 implements InterfaceC7553s52 {
    public final SessionConfiguration a;
    public final List b;

    public C7018q52(ArrayList arrayList, Executor executor, C8320uy c8320uy) {
        C8582vw1 c8582vw1;
        SessionConfiguration sessionConfiguration = new SessionConfiguration(0, C7821t52.a(arrayList), executor, c8320uy);
        this.a = sessionConfiguration;
        List<OutputConfiguration> outputConfigurations = sessionConfiguration.getOutputConfigurations();
        ArrayList arrayList2 = new ArrayList(outputConfigurations.size());
        for (OutputConfiguration outputConfiguration : outputConfigurations) {
            if (outputConfiguration == null) {
                c8582vw1 = null;
            } else {
                int i = Build.VERSION.SDK_INT;
                c8582vw1 = new C8582vw1(i >= 33 ? new C0092Aw1(outputConfiguration) : i >= 28 ? new C9654zw1(new C9386yw1(outputConfiguration)) : new C9118xw1(new C8850ww1(outputConfiguration)));
            }
            arrayList2.add(c8582vw1);
        }
        this.b = Collections.unmodifiableList(arrayList2);
    }

    @Override // defpackage.InterfaceC7553s52
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.InterfaceC7553s52
    public final int b() {
        return this.a.getSessionType();
    }

    @Override // defpackage.InterfaceC7553s52
    public final CameraCaptureSession.StateCallback c() {
        return this.a.getStateCallback();
    }

    @Override // defpackage.InterfaceC7553s52
    public final List d() {
        return this.b;
    }

    @Override // defpackage.InterfaceC7553s52
    public final MA0 e() {
        return MA0.a(this.a.getInputConfiguration());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7018q52) {
            return Objects.equals(this.a, ((C7018q52) obj).a);
        }
        return false;
    }

    @Override // defpackage.InterfaceC7553s52
    public final Executor f() {
        return this.a.getExecutor();
    }

    @Override // defpackage.InterfaceC7553s52
    public final void g(CaptureRequest captureRequest) {
        this.a.setSessionParameters(captureRequest);
    }

    @Override // defpackage.InterfaceC7553s52
    public final void h(MA0 ma0) {
        this.a.setInputConfiguration(ma0.a.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
