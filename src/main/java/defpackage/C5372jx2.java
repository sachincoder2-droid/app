package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;

/* JADX INFO: renamed from: jx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5372jx2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5372jx2(InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                InterfaceC6123mk1 interfaceC6123mk1 = this.Q;
                interfaceC6123mk1.setValue(((EnumC4305fy1) interfaceC6123mk1.getValue()) == EnumC4305fy1.Q ? EnumC4305fy1.P : EnumC4305fy1.O);
                break;
            case 1:
                InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
                EnumC4305fy1 enumC4305fy1 = (EnumC4305fy1) interfaceC6123mk2.getValue();
                EnumC4305fy1 enumC4305fy2 = EnumC4305fy1.O;
                if (enumC4305fy1 == enumC4305fy2) {
                    enumC4305fy2 = EnumC4305fy1.P;
                }
                interfaceC6123mk2.setValue(enumC4305fy2);
                break;
            case 2:
                this.Q.setValue(EnumC4305fy1.P);
                break;
            case 3:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 4:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 5:
                this.Q.setValue(null);
                break;
            case 6:
                InterfaceC6123mk1 interfaceC6123mk3 = this.Q;
                interfaceC6123mk3.setValue(Boolean.valueOf(true ^ TM2.e(interfaceC6123mk3)));
                break;
            case 7:
                ArrayList arrayList = AbstractC6827pN2.a;
                SD0 sd0 = (SD0) this.Q.getValue();
                if (sd0 != null) {
                    sd0.g(null);
                }
                break;
            case 8:
                TM2.c(this.Q, true);
                break;
            case 9:
                TM2.c(this.Q, false);
                break;
            case 10:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 11:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 12:
                C9238yN2 c9238yN2 = C9238yN2.a;
                if (C9238yN2.M > 0.0f) {
                    C9238yN2.M = 0.0f;
                    C9238yN2.j0();
                }
                Bf3.e(this.Q, 0.0f);
                break;
            case TYPE_UINT32_VALUE:
                this.Q.setValue(null);
                break;
            case TYPE_ENUM_VALUE:
                this.Q.setValue(null);
                break;
            case TYPE_SFIXED32_VALUE:
                this.Q.setValue(0);
                break;
            case 16:
                this.Q.setValue(0);
                break;
            case TYPE_SINT32_VALUE:
                this.Q.setValue(null);
                break;
            case TYPE_SINT64_VALUE:
                this.Q.setValue(null);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                InterfaceC6123mk1 interfaceC6123mk4 = this.Q;
                interfaceC6123mk4.setValue(Boolean.valueOf(true ^ ((Boolean) interfaceC6123mk4.getValue()).booleanValue()));
                break;
            case 20:
                this.Q.setValue(1);
                break;
            case 21:
                InterfaceC6123mk1 interfaceC6123mk5 = this.Q;
                interfaceC6123mk5.setValue(Integer.valueOf(((Number) interfaceC6123mk5.getValue()).intValue() + 60));
                break;
            case 22:
                this.Q.setValue(null);
                break;
            case 23:
                this.Q.setValue(null);
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.Q.setValue(null);
                break;
            case 25:
                this.Q.setValue(null);
                break;
            case 26:
                this.Q.setValue(null);
                break;
            default:
                this.Q.setValue(null);
                break;
        }
        return UG2.a;
    }
}
