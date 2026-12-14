package defpackage;

import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Arrays;

/* JADX INFO: renamed from: f51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4071f51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public MayaForegroundService T;
    public String U;
    public C3709dj0 V;
    public int W;
    public final /* synthetic */ MayaForegroundService X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ C3709dj0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4071f51(MayaForegroundService mayaForegroundService, String str, String str2, C3709dj0 c3709dj0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = mayaForegroundService;
        this.Y = str;
        this.Z = str2;
        this.a0 = c3709dj0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4071f51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4071f51(this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0085  */
    /* JADX WARN: Code duplicated, block: B:22:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int iIntValue;
        MayaForegroundService mayaForegroundService;
        int i;
        String str;
        C3709dj0 c3709dj0;
        String str2;
        String strC;
        String strI2;
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i2 = this.W;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.S;
                c3709dj0 = this.V;
                str = this.U;
                mayaForegroundService = this.T;
                Gg3.i(obj);
            }
            C5911ly1 c5911ly1 = new C5911ly1("name", str);
            C5911ly1 c5911ly2 = new C5911ly1("count", String.valueOf(i));
            C5911ly1 c5911ly3 = new C5911ly1("scanned", String.valueOf(c3709dj0.a));
            C3302cC2 c3302cC2 = C3302cC2.a;
            if (i > 0) {
                str2 = "serviceGalleryOpening";
            } else {
                str2 = "serviceGalleryEmpty";
            }
            strC = C3302cC2.c(str2, new C5911ly1[0]);
            if (strC == null) {
                strC = "";
            }
            C5911ly1[] c5911ly1Arr = {c5911ly1, c5911ly2, c5911ly3, new C5911ly1("outcome", strC)};
            GD0 gd0 = MayaForegroundService.T5;
            mayaForegroundService.getClass();
            strI2 = MayaForegroundService.I2("serviceGalleryDone", c5911ly1Arr);
            if (strI2 != null && (c3937eb1 = mayaForegroundService.P) != null) {
                C3937eb1.z0(c3937eb1, strI2, false, false, 6);
            }
            iIntValue = i;
            if (iIntValue > 0) {
                C2544Yl2 c2544Yl2 = AbstractC8125uD1.a;
                AbstractC8125uD1.a(this.X.getApplicationContext(), this.Y);
                MayaForegroundService mayaForegroundService2 = this.X;
                MayaForegroundService.d0(mayaForegroundService2, 7342, AbstractC8765wc3.h(mayaForegroundService2, R.string.system_faces_photos_title, this.Z), AbstractC8765wc3.g(this.X, R.plurals.system_faces_photos_found, iIntValue, Arrays.copyOf(new Object[]{String.valueOf(iIntValue)}, 1)));
                C7324rE0 c7324rE0 = MainActivity.n0;
                if (MainActivity.o0) {
                    C2544Yl2 c2544Yl3 = MainActivity.p0;
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, "photos_of");
                }
            }
            return UG2.a;
        }
        Gg3.i(obj);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C3803e51 c3803e51 = new C3803e51(null, this.X, this.Y);
        this.W = 1;
        obj = AbstractC5030if3.h(executorC8203uX, c3803e51, this);
        if (obj == xu) {
            return xu;
        }
        iIntValue = ((Number) obj).intValue();
        mayaForegroundService = this.X;
        if (mayaForegroundService.P != null) {
            String str3 = this.Z;
            C3709dj0 c3709dj1 = this.a0;
            this.T = mayaForegroundService;
            this.U = str3;
            this.V = c3709dj1;
            this.S = iIntValue;
            this.W = 2;
            if (mayaForegroundService.B1(6000L, this) == xu) {
                return xu;
            }
            i = iIntValue;
            str = str3;
            c3709dj0 = c3709dj1;
            C5911ly1 c5911ly4 = new C5911ly1("name", str);
            C5911ly1 c5911ly5 = new C5911ly1("count", String.valueOf(i));
            C5911ly1 c5911ly6 = new C5911ly1("scanned", String.valueOf(c3709dj0.a));
            C3302cC2 c3302cC3 = C3302cC2.a;
            if (i > 0) {
                str2 = "serviceGalleryOpening";
            } else {
                str2 = "serviceGalleryEmpty";
            }
            strC = C3302cC2.c(str2, new C5911ly1[0]);
            if (strC == null) {
                strC = "";
            }
            C5911ly1[] c5911ly1Arr2 = {c5911ly4, c5911ly5, c5911ly6, new C5911ly1("outcome", strC)};
            GD0 gd1 = MayaForegroundService.T5;
            mayaForegroundService.getClass();
            strI2 = MayaForegroundService.I2("serviceGalleryDone", c5911ly1Arr2);
            if (strI2 != null) {
                C3937eb1.z0(c3937eb1, strI2, false, false, 6);
            }
            iIntValue = i;
        }
        if (iIntValue > 0) {
            C2544Yl2 c2544Yl4 = AbstractC8125uD1.a;
            AbstractC8125uD1.a(this.X.getApplicationContext(), this.Y);
            MayaForegroundService mayaForegroundService3 = this.X;
            MayaForegroundService.d0(mayaForegroundService3, 7342, AbstractC8765wc3.h(mayaForegroundService3, R.string.system_faces_photos_title, this.Z), AbstractC8765wc3.g(this.X, R.plurals.system_faces_photos_found, iIntValue, Arrays.copyOf(new Object[]{String.valueOf(iIntValue)}, 1)));
            C7324rE0 c7324rE1 = MainActivity.n0;
            if (MainActivity.o0) {
                C2544Yl2 c2544Yl5 = MainActivity.p0;
                c2544Yl5.getClass();
                c2544Yl5.j(null, "photos_of");
            }
        }
        return UG2.a;
    }
}
