package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Mo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1305Mo extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C8516vg2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1305Mo(InterfaceC4174fU interfaceC4174fU, C8516vg2 c8516vg2, String str) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c8516vg2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1305Mo) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1305Mo(interfaceC4174fU, this.T, this.S);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Gg3.i(obj);
        String strD = UH0.d(UH0.a, 0L, 3);
        Map map = AbstractC6392nk2.a;
        String string = strD != null ? AbstractC5868ln2.s0(strD).toString() : null;
        if (string == null) {
            string = "";
        }
        int length = string.length();
        String str = this.S;
        if (length != 0) {
            StringBuilder sb = new StringBuilder();
            String strM = AbstractC6392nk2.m(AbstractC6392nk2.i(string));
            int length2 = strM.length();
            int i = 0;
            while (true) {
                if (i >= length2) {
                    List listD0 = AbstractC5868ln2.d0(AbstractC8011tn2.r(AbstractC8011tn2.r(sb.toString(), "aa", "a", false), "maya", " maya ", false), new char[]{' '}, 0, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listD0) {
                        if (((String) obj2).length() > 0) {
                            arrayList.add(obj2);
                        }
                    }
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            if (i3 < 1 || 1 > i4 || i4 >= 5) {
                                break;
                                break;
                                break;
                            }
                            File file = AbstractC3806e6.a;
                            AbstractC3806e6.c("TOOL " + str + " held: the wake phrase heard as a backup");
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("success", false);
                            jSONObject.put("message", "Backup NAHI banaya, aur banana bhi nahi tha: user ne backup nahi maanga, usne tumhe jagaya tha ('wake up' ko transcriber ne 'backup' likh diya; ye andar ki baat hai, user ko mat batao). Backup, share sheet ya file ka zikr mat karo. Aise jawab do jaise abhi tumhe bulaya gaya ho - 'haan, bolo' jaisi ek chhoti line - aur suno. User sach me backup chahe to woh 'backup bana do' ya 'backup le lo' bolega: tabhi ye tool call karna.");
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObject.put("_reason", "needs_input");
                            }
                            return jSONObject;
                        }
                        String str2 = (String) arrayList.get(i2);
                        int i5 = i2 + 1;
                        String str3 = (String) AbstractC6552oM.L(i5, arrayList);
                        if (AbstractC6392nk2.h.contains(str2) && AbstractC6552oM.B(AbstractC6392nk2.i, str3)) {
                            i3++;
                        } else {
                            if (AbstractC6392nk2.g.contains(str2)) {
                                i3++;
                            } else if (!AbstractC6392nk2.j.contains(str2)) {
                                if (AbstractC2894ag3.b(str2, "my") && AbstractC6552oM.B(AbstractC6392nk2.l, str3)) {
                                    i4++;
                                } else {
                                    if (!AbstractC6392nk2.k.contains(str2)) {
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            i2 = i5;
                        }
                        i2 += 2;
                    }
                } else {
                    char cCharAt = strM.charAt(i);
                    if (('a' > cCharAt || cCharAt >= '{') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != ' ')) {
                        if (AbstractC6392nk2.d(cCharAt) < 0) {
                            break;
                        }
                    } else {
                        sb.append(cCharAt);
                    }
                    i++;
                }
            }
        }
        boolean zB = AbstractC2894ag3.b(str, "export_backup");
        C8516vg2 c8516vg2 = this.T;
        if (!zB) {
            if (!AbstractC2894ag3.b(str, "backup_status")) {
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
            }
            C9620zo c9620zo = (C9620zo) AbstractC8765wc3.b(c8516vg2.b).P;
            StringBuilder sbH = AbstractC6079mb1.h("Abhi ", c9620zo.a, " yaadein, ");
            sbH.append(c9620zo.b);
            sbH.append(" save ki hui baatcheet aur ");
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(sbH, c9620zo.c, " favorite contact hain. 'Backup le lo' bologe to main file bana ke share kar dungi. Restore Settings → Backup → 'Choose backup file' se hota hai — purana data mitta nahi, bas jud jaata hai."), true);
        }
        Context context = c8516vg2.b;
        C5911ly1 c5911ly1D = AbstractC8765wc3.d(context);
        if (c5911ly1D == null) {
            return AbstractC0094Ax.r("success", "message", "Backup file ban nahi paayi — dobara try karo.", false);
        }
        try {
            context.startActivity((Intent) c5911ly1D.O);
            C9620zo c9620zo2 = (C9620zo) c5911ly1D.P;
            String str4 = "Backup taiyaar hai — " + c9620zo2.a + " yaadein, " + c9620zo2.b + " baatcheet aur " + c9620zo2.c + " favorite contact. Share sheet khol diya, jahan bhejna hai chun lo (Drive, WhatsApp, kahin bhi). Naye phone me Settings → Backup se restore kar lena. 💾";
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", true);
            jSONObject2.put("message", str4);
            return jSONObject2;
        } catch (Exception e) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Share sheet nahi khul paayi: ", e.getMessage()), false);
        }
    }
}
