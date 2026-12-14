package defpackage;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.common.internal.a;

/* JADX INFO: loaded from: classes.dex */
public final class L03 extends HandlerC5267jZ2 {
    public final /* synthetic */ a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L03(a aVar, Looper looper) {
        super(looper, 4);
        this.a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0141  */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        if (this.a.v.get() != message.arg1) {
            int i = message.what;
            if (i == 2 || i == 1 || i == 7) {
                AbstractC6875pZ2 abstractC6875pZ2 = (AbstractC6875pZ2) message.obj;
                abstractC6875pZ2.getClass();
                abstractC6875pZ2.d();
                return;
            }
            return;
        }
        int i2 = message.what;
        if (i2 != 1 && i2 != 7) {
            if (i2 == 4) {
                this.a.getClass();
            } else if (i2 == 5) {
            }
            if (!this.a.f()) {
                AbstractC6875pZ2 abstractC6875pZ3 = (AbstractC6875pZ2) message.obj;
                abstractC6875pZ3.getClass();
                abstractC6875pZ3.d();
                return;
            }
        } else if (!this.a.f()) {
            AbstractC6875pZ2 abstractC6875pZ4 = (AbstractC6875pZ2) message.obj;
            abstractC6875pZ4.getClass();
            abstractC6875pZ4.d();
            return;
        }
        int i3 = message.what;
        if (i3 == 4) {
            a aVar = this.a;
            aVar.s = new VQ(message.arg2);
            if (!aVar.t && !TextUtils.isEmpty(aVar.r()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(aVar.r());
                    a aVar2 = this.a;
                    if (!aVar2.t) {
                        aVar2.v(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            a aVar3 = this.a;
            VQ vq = aVar3.s;
            if (vq == null) {
                vq = new VQ(8);
            }
            aVar3.i.i(vq);
            this.a.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i3 == 5) {
            a aVar4 = this.a;
            VQ vq2 = aVar4.s;
            if (vq2 == null) {
                vq2 = new VQ(8);
            }
            aVar4.i.i(vq2);
            this.a.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i3 == 3) {
            Object obj2 = message.obj;
            this.a.i.i(new VQ(message.arg2, obj2 instanceof PendingIntent ? (PendingIntent) obj2 : null));
            this.a.getClass();
            System.currentTimeMillis();
            return;
        }
        if (i3 == 6) {
            this.a.v(5, null);
            C2659Zo1 c2659Zo1 = this.a.n;
            if (c2659Zo1 != null) {
                ((InterfaceC0259Cm0) c2659Zo1.P).a(message.arg2);
            }
            this.a.getClass();
            System.currentTimeMillis();
            a.u(this.a, 5, 1, null);
            return;
        }
        if (i3 == 2 && !this.a.a()) {
            AbstractC6875pZ2 abstractC6875pZ5 = (AbstractC6875pZ2) message.obj;
            abstractC6875pZ5.getClass();
            abstractC6875pZ5.d();
            return;
        }
        int i4 = message.what;
        if (i4 != 2 && i4 != 1 && i4 != 7) {
            new Exception();
            return;
        }
        AbstractC6875pZ2 abstractC6875pZ6 = (AbstractC6875pZ2) message.obj;
        synchronized (abstractC6875pZ6) {
            try {
                obj = abstractC6875pZ6.a;
                if (abstractC6875pZ6.b) {
                    abstractC6875pZ6.toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            abstractC6875pZ6.a();
        }
        synchronized (abstractC6875pZ6) {
            abstractC6875pZ6.b = true;
        }
        abstractC6875pZ6.d();
    }
}
