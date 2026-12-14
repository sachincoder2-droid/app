package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: wE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8663wE extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Resources U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8663wE(Context context, Resources resources, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = resources;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8663wE c8663wE = (C8663wE) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8663wE.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8663wE c8663wE = new C8663wE(this.T, this.U, interfaceC4174fU);
        c8663wE.S = obj;
        return c8663wE;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        BitmapFactory.Options options;
        C6613ob[] c6613obArr;
        Iterator it;
        Resources resources;
        UG2 ug2 = UG2.a;
        Gg3.i(obj);
        try {
            try {
                SharedPreferences sharedPreferences = this.T.getApplicationContext().getSharedPreferences("chess_ui", 0);
                C9126xy1 c9126xy1 = AbstractC8931xE.a;
                AbstractC8931xE.c.i(AbstractC9316yf3.i(sharedPreferences.getInt("board_theme", 1), 0, AbstractC8931xE.b.size() - 1));
                AbstractC8931xE.d.i(AbstractC9316yf3.i(sharedPreferences.getInt("piece_set", 1), 0, 1));
                while (true) {
                    boolean zHasNext = it.hasNext();
                    resources = this.U;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    C5911ly1 c5911ly1 = (C5911ly1) entry.getValue();
                    c6613obArr[iIntValue] = new C6613ob(BitmapFactory.decodeResource(resources, ((Number) c5911ly1.O).intValue(), options));
                    c6613obArr[iIntValue | 8] = new C6613ob(BitmapFactory.decodeResource(resources, ((Number) c5911ly1.P).intValue(), options));
                }
            } catch (Throwable unused) {
            }
            options = new BitmapFactory.Options();
            options.inScaled = false;
            c6613obArr = new C6613ob[16];
            it = PU0.g(new C5911ly1(new Integer(1), new C5911ly1(new Integer(R.drawable.chess_w_pawn), new Integer(R.drawable.chess_b_pawn))), new C5911ly1(new Integer(2), new C5911ly1(new Integer(R.drawable.chess_w_knight), new Integer(R.drawable.chess_b_knight))), new C5911ly1(new Integer(3), new C5911ly1(new Integer(R.drawable.chess_w_bishop), new Integer(R.drawable.chess_b_bishop))), new C5911ly1(new Integer(4), new C5911ly1(new Integer(R.drawable.chess_w_rook), new Integer(R.drawable.chess_b_rook))), new C5911ly1(new Integer(5), new C5911ly1(new Integer(R.drawable.chess_w_queen), new Integer(R.drawable.chess_b_queen))), new C5911ly1(new Integer(6), new C5911ly1(new Integer(R.drawable.chess_w_king), new Integer(R.drawable.chess_b_king)))).entrySet().iterator();
            C6613ob[] c6613obArr2 = new C6613ob[16];
            for (Map.Entry entry2 : PU0.g(new C5911ly1(new Integer(1), new C5911ly1(new Integer(R.drawable.chess_f_w_pawn), new Integer(R.drawable.chess_f_b_pawn))), new C5911ly1(new Integer(2), new C5911ly1(new Integer(R.drawable.chess_f_w_knight), new Integer(R.drawable.chess_f_b_knight))), new C5911ly1(new Integer(3), new C5911ly1(new Integer(R.drawable.chess_f_w_bishop), new Integer(R.drawable.chess_f_b_bishop))), new C5911ly1(new Integer(4), new C5911ly1(new Integer(R.drawable.chess_f_w_rook), new Integer(R.drawable.chess_f_b_rook))), new C5911ly1(new Integer(5), new C5911ly1(new Integer(R.drawable.chess_f_w_queen), new Integer(R.drawable.chess_f_b_queen))), new C5911ly1(new Integer(6), new C5911ly1(new Integer(R.drawable.chess_f_w_king), new Integer(R.drawable.chess_f_b_king)))).entrySet()) {
                int iIntValue2 = ((Number) entry2.getKey()).intValue();
                C5911ly1 c5911ly2 = (C5911ly1) entry2.getValue();
                c6613obArr2[iIntValue2] = new C6613ob(BitmapFactory.decodeResource(resources, ((Number) c5911ly2.O).intValue(), options));
                c6613obArr2[iIntValue2 | 8] = new C6613ob(BitmapFactory.decodeResource(resources, ((Number) c5911ly2.P).intValue(), options));
            }
            C9126xy1 c9126xy2 = AbstractC8931xE.a;
            AbstractC8931xE.a.setValue(new C8127uE(new C6613ob(BitmapFactory.decodeResource(resources, R.drawable.chess_board, options)), c6613obArr, c6613obArr2));
            nu1 = ug2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            AbstractC8931xE.e.set(false);
        }
        return ug2;
    }
}
