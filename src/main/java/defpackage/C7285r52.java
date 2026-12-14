package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: r52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7285r52 implements InterfaceC7553s52 {
    public final List a;
    public final CameraCaptureSession.StateCallback b;
    public final Executor c;
    public MA0 e = null;
    public final int d = 0;

    public C7285r52(ArrayList arrayList, Executor executor, C8320uy c8320uy) {
        this.a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.b = c8320uy;
        this.c = executor;
    }

    @Override // defpackage.InterfaceC7553s52
    public final Object a() {
        return null;
    }

    @Override // defpackage.InterfaceC7553s52
    public final int b() {
        return this.d;
    }

    @Override // defpackage.InterfaceC7553s52
    public final CameraCaptureSession.StateCallback c() {
        return this.b;
    }

    @Override // defpackage.InterfaceC7553s52
    public final List d() {
        return this.a;
    }

    @Override // defpackage.InterfaceC7553s52
    public final MA0 e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7285r52) {
            C7285r52 c7285r52 = (C7285r52) obj;
            if (Objects.equals(this.e, c7285r52.e) && this.d == c7285r52.d) {
                List list = this.a;
                int size = list.size();
                List list2 = c7285r52.a;
                if (size == list2.size()) {
                    for (int i = 0; i < list.size(); i++) {
                        if (!((C8582vw1) list.get(i)).equals(list2.get(i))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC7553s52
    public final Executor f() {
        return this.c;
    }

    @Override // defpackage.InterfaceC7553s52
    public final void g(CaptureRequest captureRequest) {
    }

    @Override // defpackage.InterfaceC7553s52
    public final void h(MA0 ma0) {
        if (this.d == 1) {
            throw new UnsupportedOperationException("Method not supported for high speed session types");
        }
        this.e = ma0;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 31;
        int i = (iHashCode << 5) - iHashCode;
        MA0 ma0 = this.e;
        int iHashCode2 = (ma0 == null ? 0 : ma0.a.hashCode()) ^ i;
        return this.d ^ ((iHashCode2 << 5) - iHashCode2);
    }
}
