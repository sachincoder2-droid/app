package defpackage;

import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7524s extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7524s(int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i;
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                P73.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 1:
                ((Number) obj2).intValue();
                P73.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 2:
                ((Number) obj2).intValue();
                P73.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 3:
                ((Number) obj2).intValue();
                AbstractC4088f83.b(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 4:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.i(this.Q, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 0, 0, 131070);
                }
                return UG2.a;
            case 5:
                ((Number) obj2).intValue();
                L83.k(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 6:
                ((Number) obj2).intValue();
                Y83.g(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 7:
                ((Number) obj2).intValue();
                AbstractC4207fb3.g(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 8:
                ((Number) obj2).intValue();
                AbstractC4207fb3.g(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 9:
                ((Number) obj2).intValue();
                AbstractC5016ic3.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 10:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    c7639sQ2.b0(110778516);
                    int i2 = this.Q;
                    String strI = i2 == 0 ? AbstractC5952m63.i(R.string.settings_voice_awareness_off, c7639sQ2) : AbstractC0094Ax.e(i2, "s");
                    c7639sQ2.r(false);
                    DA2.b(strI, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65534);
                }
                return UG2.a;
            case 11:
                ((Number) obj2).intValue();
                AbstractC9301yc3.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 12:
                ((Number) obj2).intValue();
                Re3.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    String strI2 = AbstractC5952m63.i(this.Q, c7639sQ3);
                    C4506gi.a.a();
                    DA2.b(strI2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ3, 0, 0, 131066);
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                AbstractC5307jh3.y(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                ((Number) obj2).intValue();
                Fh3.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 16:
                ((Number) obj2).intValue();
                Jh3.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case TYPE_SINT32_VALUE:
                ((Number) obj2).intValue();
                AbstractC5312ji3.b(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case TYPE_SINT64_VALUE:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                ((Number) obj2).intValue();
                c7639sQ4.b0(-1451087197);
                int i3 = this.Q;
                if (i3 == 1) {
                    i = android.R.string.cut;
                } else if (i3 == 2) {
                    i = android.R.string.copy;
                } else if (i3 == 3) {
                    i = android.R.string.paste;
                } else {
                    if (i3 != 4) {
                        throw null;
                    }
                    i = android.R.string.selectAll;
                }
                String strI3 = AbstractC5952m63.i(i, c7639sQ4);
                c7639sQ4.r(false);
                return strI3;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Number) obj2).intValue();
                Y43.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 20:
                ((Number) obj2).intValue();
                AbstractC5952m63.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 21:
                ((Number) obj2).intValue();
                AbstractC4083f73.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 22:
                ((Number) obj2).intValue();
                AbstractC8368v73.a(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 23:
                ((Number) obj2).intValue();
                AbstractC4911iD0.d(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    DA2.b(AbstractC5952m63.i(this.Q, c7639sQ5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ5, 0, 0, 131070);
                }
                return UG2.a;
            case 25:
                ((Number) obj2).intValue();
                AbstractC9264yU0.c(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 26:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    DA2.b(AbstractC5952m63.i(this.Q, c7639sQ6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ6, 0, 0, 65534);
                }
                return UG2.a;
            case 27:
                ((Number) obj2).intValue();
                AbstractC5257jX0.d(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            case 28:
                ((Number) obj2).intValue();
                AbstractC8331v01.b(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
            default:
                ((Number) obj2).intValue();
                AbstractC6190n03.d(Gf3.e(this.Q | 1), (C7639sQ) obj);
                return UG2.a;
        }
    }
}
