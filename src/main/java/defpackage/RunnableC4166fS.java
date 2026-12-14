package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: fS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC4166fS implements Runnable {
    public final /* synthetic */ int O;
    public Object P;
    public Object Q;
    public Object R;

    public /* synthetic */ RunnableC4166fS() {
        this.O = 1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        C8795wi3 c8795wi3E;
        Object objCall = null;
        switch (this.O) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.R;
                Context context = (Context) this.Q;
                Intent intent = (Intent) this.P;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    Ki3 ki3W = Ki3.w();
                    int i2 = ConstraintProxyUpdateReceiver.a;
                    ki3W.getClass();
                    AbstractC1655Px1.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    AbstractC1655Px1.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    AbstractC1655Px1.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    AbstractC1655Px1.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                try {
                    objCall = ((Callable) this.P).call();
                    break;
                } catch (Exception unused) {
                }
                ((Handler) this.R).post(new RunnableC2218Vi0(7, (C8082u40) ((InterfaceC7379rS) this.Q), objCall));
                return;
            case 2:
                ((C8693wL1) this.P).h((C1504Ol2) this.Q, (AW2) this.R);
                return;
            case 3:
                C8679wI c8679wI = (C8679wI) this.P;
                Intent intent2 = c8679wI.O;
                String stringExtra = intent2.getStringExtra("google.message_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("message_id");
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    c8795wi3E = W83.k(null);
                } else {
                    Bundle bundle = new Bundle();
                    Intent intent3 = c8679wI.O;
                    String stringExtra2 = intent3.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent3.getStringExtra("message_id");
                    }
                    bundle.putString("google.message_id", stringExtra2);
                    Intent intent4 = c8679wI.O;
                    Integer numValueOf = intent4.hasExtra("google.product_id") ? Integer.valueOf(intent4.getIntExtra("google.product_id", 0)) : null;
                    if (numValueOf != null) {
                        bundle.putInt("google.product_id", numValueOf.intValue());
                    }
                    bundle.putBoolean("supports_message_handled", true);
                    Xh3 xh3D = Xh3.d((Context) this.Q);
                    synchronized (xh3D) {
                        i = xh3D.a;
                        xh3D.a = 1 + i;
                    }
                    c8795wi3E = xh3D.e(new Sf3(i, 2, bundle, 0));
                }
                c8795wi3E.a(ExecutorC3510d00.Q, new C2659Zo1((CountDownLatch) this.R, 16));
                return;
            default:
                Ei3 ei3 = (Ei3) this.P;
                HashMap map = ei3.j;
                Vf3 vf3 = (Vf3) this.Q;
                F13 f13 = (F13) map.get(vf3);
                if (f13 != null) {
                    for (Object obj : (C4589h13) f13.b()) {
                        Collection collection = (Collection) f13.Q.get(obj);
                        Collection arrayList = collection;
                        if (collection == null) {
                            arrayList = new ArrayList(3);
                        }
                        List list = (List) arrayList;
                        ArrayList arrayList2 = new ArrayList(list instanceof RandomAccess ? new C5123j13(f13, obj, list, null) : new C7802t13(f13, obj, list, null));
                        Collections.sort(arrayList2);
                        C4561gv1 c4561gv1 = new C4561gv1();
                        Iterator it = arrayList2.iterator();
                        long jLongValue = 0;
                        while (it.hasNext()) {
                            jLongValue += ((Long) it.next()).longValue();
                        }
                        c4561gv1.c = Long.valueOf((jLongValue / ((long) arrayList2.size())) & Long.MAX_VALUE);
                        c4561gv1.a = Long.valueOf(Ei3.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        c4561gv1.f = Long.valueOf(Ei3.a(arrayList2, 75.0d) & Long.MAX_VALUE);
                        c4561gv1.e = Long.valueOf(Ei3.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        c4561gv1.d = Long.valueOf(Ei3.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        c4561gv1.b = Long.valueOf(Ei3.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        C8512vf3 c8512vf3 = new C8512vf3(c4561gv1);
                        int size = arrayList2.size();
                        C2659Zo1 c2659Zo1 = (C2659Zo1) this.R;
                        c2659Zo1.getClass();
                        C7019q53 c7019q53 = (C7019q53) obj;
                        C4561gv1 c4561gv2 = new C4561gv1();
                        c4561gv2.c = ((Mb3) c2659Zo1.P).i ? Tf3.TYPE_THICK : Tf3.TYPE_THIN;
                        C2231Vl1 c2231Vl1 = new C2231Vl1(19, false);
                        c2231Vl1.Q = Integer.valueOf(size & Reader.READ_DONE);
                        c2231Vl1.P = c7019q53;
                        c2231Vl1.R = c8512vf3;
                        c4561gv2.f = new C8358v53(c2231Vl1);
                        X63.O.execute(new UC(ei3, new C0991Jn0(c4561gv2, 0), vf3, ei3.c()));
                    }
                    map.remove(vf3);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC4166fS(Context context, C8679wI c8679wI, CountDownLatch countDownLatch) {
        this.O = 3;
        this.Q = context;
        this.P = c8679wI;
        this.R = countDownLatch;
    }

    public /* synthetic */ RunnableC4166fS(Object obj, Object obj2, Object obj3, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }

    public /* synthetic */ RunnableC4166fS(Ei3 ei3, C2659Zo1 c2659Zo1) {
        this.O = 4;
        Vf3 vf3 = Vf3.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
        this.P = ei3;
        this.Q = vf3;
        this.R = c2659Zo1;
    }
}
