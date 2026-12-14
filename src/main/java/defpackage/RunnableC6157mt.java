package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.widget.Toast;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: renamed from: mt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6157mt implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ RunnableC6157mt(int i, C3383cX c3383cX, HS2 hs2) {
        this.O = 5;
        this.P = i;
        this.Q = c3383cX;
        this.R = hs2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1850Ru0 c1850Ru0L;
        InterfaceC0555Fi0 interfaceC0555Fi0;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        switch (this.O) {
            case 0:
                Object[] objArr = {(String) this.R};
                Context context = (Context) this.Q;
                Toast.makeText(context, AbstractC8765wc3.h(context, this.P, objArr), 1).show();
                return;
            case 1:
                ((CameraCaptureSession.CaptureCallback) ((C7780sx) this.Q).b).onCaptureSequenceAborted((CameraCaptureSession) this.R, this.P);
                return;
            case 2:
                ((C0514Ey) this.Q).a.onError((CameraDevice) this.R, this.P);
                return;
            case 3:
                Object obj = ((C3514d1) this.R).a;
                C8967xN c8967xN = (C8967xN) this.Q;
                String str = (String) c8967xN.a.get(Integer.valueOf(this.P));
                if (str == null) {
                    return;
                }
                L2 l2 = (L2) c8967xN.e.get(str);
                if ((l2 != null ? l2.a : null) == null) {
                    c8967xN.g.remove(str);
                    c8967xN.f.put(str, obj);
                    return;
                } else {
                    H2 h2 = l2.a;
                    if (c8967xN.d.remove(str)) {
                        h2.a(obj);
                        return;
                    }
                    return;
                }
            case 4:
                ((C8967xN) this.Q).a(this.P, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.R));
                return;
            case 5:
                int i = this.P;
                C3383cX c3383cX = (C3383cX) this.Q;
                HS2 hs2 = (HS2) this.R;
                if (i == c3383cX.g.get() && c3383cX.h && System.currentTimeMillis() - c3383cX.i >= 4000) {
                    try {
                        ((C7098qO1) hs2).j("{\"type\":\"KeepAlive\"}");
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            case 6:
                ((C9551zZ) this.Q).b.b(this.P, (Serializable) this.R);
                return;
            case 7:
                C1954Su0 c1954Su0 = (C1954Su0) this.Q;
                C6120mj2 c6120mj2 = (C6120mj2) this.R;
                int i2 = this.P;
                if (c1954Su0.V || c1954Su0.W) {
                    return;
                }
                InterfaceC0139Bi0 interfaceC0139Bi1 = AbstractC7753sq0.a;
                try {
                    c1954Su0.j(c6120mj2, i2, false);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            default:
                C1954Su0 c1954Su1 = (C1954Su0) this.Q;
                byte[] bArr = (byte[]) this.R;
                int i3 = this.P;
                try {
                    if (!c1954Su1.V && !c1954Su1.W && (c1850Ru0L = c1954Su1.l(bArr, false, null)) != null) {
                        boolean z = Ue3.d(c1850Ru0L.a, c1850Ru0L.b, c1850Ru0L.c, c1954Su1.N.e()) == 1;
                        boolean z2 = i3 != 0 && c1954Su1.s == i3;
                        if (z2) {
                            if (z) {
                                Map map = AbstractC6673oo.a;
                                c1954Su1.v = AbstractC6673oo.f(c1850Ru0L.a).size();
                            }
                            c1954Su1.x = ((Number) c1954Su1.c.a()).longValue();
                            c1954Su1.w++;
                            int i4 = c1954Su1.z;
                            if (i4 >= 0 && bArr.length >= i4) {
                                c1954Su1.z = -1;
                                LS1 ls1 = AbstractC3999ep.a;
                                if (i3 > 0 && (interfaceC0139Bi0 = AbstractC3999ep.g) != null) {
                                    interfaceC0139Bi0.k(Integer.valueOf(i3));
                                }
                            }
                        }
                        if (z && !c1954Su1.V && !c1954Su1.W) {
                            c1954Su1.a.d(c1850Ru0L.a);
                        }
                        if (z && z2 && !c1954Su1.V && !c1954Su1.W) {
                            LS1 ls2 = AbstractC3999ep.a;
                            String str2 = c1850Ru0L.a;
                            if (i3 > 0 && (interfaceC0555Fi0 = AbstractC3999ep.h) != null) {
                                interfaceC0555Fi0.j(Integer.valueOf(i3), str2);
                            }
                        }
                        break;
                    }
                    return;
                } finally {
                    c1954Su1.J.set(false);
                }
        }
    }

    public /* synthetic */ RunnableC6157mt(Object obj, int i, Object obj2, int i2) {
        this.O = i2;
        this.Q = obj;
        this.P = i;
        this.R = obj2;
    }

    public /* synthetic */ RunnableC6157mt(Object obj, Object obj2, int i, int i2) {
        this.O = i2;
        this.Q = obj;
        this.R = obj2;
        this.P = i;
    }
}
