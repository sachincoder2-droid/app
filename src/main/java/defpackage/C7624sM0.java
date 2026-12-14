package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import org.json.JSONException;

/* JADX INFO: renamed from: sM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7624sM0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ WM0 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7624sM0(WM0 wm0, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = wm0;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7624sM0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7624sM0(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0086  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        String str;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str2 = (String) this.V.getValue();
            this.S = 1;
            obj = this.T.d(str2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        GK2 gk2 = (GK2) obj;
        if (!(gk2 instanceof FK2)) {
            boolean z = gk2 instanceof DK2;
            InterfaceC6123mk1 interfaceC6123mk1 = this.W;
            if (z) {
                C7324rE0 c7324rE0 = WM0.w;
                DK2 dk2 = (DK2) gk2;
                switch (dk2.a) {
                    case "deactivated":
                        str = "Yeh license deactivate ho gaya hai. getmaya.online/contact pe baat karo.";
                        break;
                    case "invalid_key":
                        str = "Yeh key galat lag rahi hai... ek baar check karke dobara try karo na 🥺";
                        break;
                    case "unverified":
                        str = "Server ka jawaab verify nahi ho paaya. Wifi ya mobile data badal ke dobara try karo — key theek ho sakti hai.";
                        break;
                    case "clock_skew":
                        str = "Tumhare phone ki date/time galat hai isliye verify nahi ho paaya. Settings > Date & time me 'automatic' on karke dobara try karo — key theek hai.";
                        break;
                    case "already_activated":
                        str = "Yeh key kisi aur phone pe already active hai. Website dashboard pe jaake 'Unlink phone' karo, phir yahan try karo.";
                        break;
                    default:
                        str = dk2.b;
                        if (str.length() == 0) {
                            str = "Kuch gadbad ho gayi... thodi der baad try karo.";
                        }
                        break;
                }
                interfaceC6123mk1.setValue(str);
            } else if (gk2 instanceof EK2) {
                interfaceC6123mk1.setValue(AbstractC8765wc3.h(this.U, R.string.shell_lic_no_internet, new Object[0]));
            }
        }
        this.X.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
