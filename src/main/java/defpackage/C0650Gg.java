package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;

/* JADX INFO: renamed from: Gg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0650Gg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C5303jh U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0650Gg(boolean z, Context context, C5303jh c5303jh, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = z;
        this.T = context;
        this.U = c5303jh;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0650Gg) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0650Gg(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Set set = AbstractC5036ih.a;
        C0772Hk1 c0772Hk1 = WD1.a;
        boolean z = false;
        boolean z2 = WD1.e(this.T) != null;
        C5303jh c5303jh = this.U;
        boolean z3 = c5303jh.a.getBoolean("home_card_gone", false);
        SharedPreferences sharedPreferences = c5303jh.a;
        long j = sharedPreferences.getLong("home_card_at", 0L);
        if (this.S && !z2 && !z3) {
            if (j != 0) {
                long j2 = jCurrentTimeMillis - j;
                if (0 <= j2 && j2 < 2592000000L) {
                    z = true;
                }
            } else {
                z = true;
            }
        }
        if (z && sharedPreferences.getLong("home_card_at", 0L) == 0) {
            sharedPreferences.edit().putLong("home_card_at", jCurrentTimeMillis).apply();
        }
        return Boolean.valueOf(z);
    }
}
