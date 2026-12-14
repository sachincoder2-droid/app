package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.view.KeyEvent;
import java.io.File;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Dd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0328Dd1 implements InterfaceC3035bC2 {
    public final Context a;
    public final List b = AbstractC6820pM.i("media_play_pause", "media_next", "media_previous", "media_stop");

    public C0328Dd1(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x018b  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:118:0x01be  */
    /* JADX WARN: Code duplicated, block: B:170:0x025a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0272  */
    /* JADX WARN: Code duplicated, block: B:180:0x0275  */
    /* JADX WARN: Code duplicated, block: B:182:0x0278  */
    /* JADX WARN: Code duplicated, block: B:184:0x027b  */
    /* JADX WARN: Code duplicated, block: B:186:0x027e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0281  */
    /* JADX WARN: Code duplicated, block: B:189:0x0284  */
    /* JADX WARN: Code duplicated, block: B:191:0x028a  */
    /* JADX WARN: Code duplicated, block: B:192:0x028d  */
    /* JADX WARN: Code duplicated, block: B:193:0x0290  */
    /* JADX WARN: Code duplicated, block: B:194:0x0293  */
    /* JADX WARN: Code duplicated, block: B:195:0x0296  */
    /* JADX WARN: Code duplicated, block: B:198:0x02bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:199:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:202:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:204:0x02ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:207:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:214:0x02dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x02de  */
    /* JADX WARN: Code duplicated, block: B:220:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:234:0x0325 A[Catch: Exception -> 0x0314, TryCatch #3 {Exception -> 0x0314, blocks: (B:227:0x030b, B:224:0x0304, B:234:0x0325, B:235:0x035d, B:238:0x0369, B:239:0x0376, B:241:0x037a), top: B:264:0x030b }] */
    /* JADX WARN: Code duplicated, block: B:238:0x0369 A[Catch: Exception -> 0x0314, TRY_ENTER, TryCatch #3 {Exception -> 0x0314, blocks: (B:227:0x030b, B:224:0x0304, B:234:0x0325, B:235:0x035d, B:238:0x0369, B:239:0x0376, B:241:0x037a), top: B:264:0x030b }] */
    /* JADX WARN: Code duplicated, block: B:239:0x0376 A[Catch: Exception -> 0x0314, TryCatch #3 {Exception -> 0x0314, blocks: (B:227:0x030b, B:224:0x0304, B:234:0x0325, B:235:0x035d, B:238:0x0369, B:239:0x0376, B:241:0x037a), top: B:264:0x030b }] */
    /* JADX WARN: Code duplicated, block: B:241:0x037a A[Catch: Exception -> 0x0314, TRY_LEAVE, TryCatch #3 {Exception -> 0x0314, blocks: (B:227:0x030b, B:224:0x0304, B:234:0x0325, B:235:0x035d, B:238:0x0369, B:239:0x0376, B:241:0x037a), top: B:264:0x030b }] */
    /* JADX WARN: Code duplicated, block: B:244:0x038d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0393 A[Catch: Exception -> 0x03b6, TryCatch #2 {Exception -> 0x03b6, blocks: (B:245:0x038f, B:246:0x0393, B:248:0x0399, B:251:0x03ac, B:252:0x03b0, B:253:0x03b5), top: B:263:0x0378 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x0399 A[Catch: Exception -> 0x03b6, TryCatch #2 {Exception -> 0x03b6, blocks: (B:245:0x038f, B:246:0x0393, B:248:0x0399, B:251:0x03ac, B:252:0x03b0, B:253:0x03b5), top: B:263:0x0378 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:251:0x03ac A[Catch: Exception -> 0x03b6, TryCatch #2 {Exception -> 0x03b6, blocks: (B:245:0x038f, B:246:0x0393, B:248:0x0399, B:251:0x03ac, B:252:0x03b0, B:253:0x03b5), top: B:263:0x0378 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x03b0 A[Catch: Exception -> 0x03b6, TryCatch #2 {Exception -> 0x03b6, blocks: (B:245:0x038f, B:246:0x0393, B:248:0x0399, B:251:0x03ac, B:252:0x03b0, B:253:0x03b5), top: B:263:0x0378 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:91:0x016d  */
    /* JADX WARN: Instruction removed from duplicated block: B:234:0x0325, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v101, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x0308 -> B:264:0x030b). Please report as a decompilation issue!!! */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0224Cd1 c0224Cd1;
        ?? r2;
        ?? R;
        EnumC3412cd1 enumC3412cd1;
        String string;
        C0328Dd1 c0328Dd1;
        EnumC3412cd1 enumC3412cd2;
        AudioManager audioManager;
        boolean zIsMusicActive;
        int iOrdinal;
        int i;
        int i2;
        EnumC3412cd1 enumC3412cd3;
        boolean z;
        String str2;
        int iOrdinal2;
        boolean z2;
        boolean zIsMusicActive2;
        EnumC3412cd1 enumC3412cd4;
        AudioManager audioManager2;
        boolean z3;
        boolean z4;
        long j;
        String str3;
        String str4;
        P63 p63C;
        boolean z5;
        String str5;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        long j2;
        if (interfaceC4174fU instanceof C0224Cd1) {
            c0224Cd1 = (C0224Cd1) interfaceC4174fU;
            int i3 = c0224Cd1.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0224Cd1.Y = i3 - Integer.MIN_VALUE;
            } else {
                c0224Cd1 = new C0224Cd1(this, interfaceC4174fU);
            }
        } else {
            c0224Cd1 = new C0224Cd1(this, interfaceC4174fU);
        }
        Object obj = c0224Cd1.W;
        XU xu = XU.O;
        int i4 = c0224Cd1.Y;
        EnumC3412cd1 enumC3412cd5 = EnumC3412cd1.O;
        EnumC3412cd1 enumC3412cd6 = EnumC3412cd1.Q;
        String str6 = "error";
        try {
            if (i4 != 0) {
                try {
                    if (i4 == 1) {
                        enumC3412cd2 = (EnumC3412cd1) c0224Cd1.S;
                        c0328Dd1 = (C0328Dd1) c0224Cd1.R;
                        Gg3.i(obj);
                    } else if (i4 == 2) {
                        z = c0224Cd1.T;
                        audioManager = (AudioManager) c0224Cd1.S;
                        EnumC3412cd1 enumC3412cd7 = (EnumC3412cd1) c0224Cd1.R;
                        Gg3.i(obj);
                        enumC3412cd3 = enumC3412cd7;
                        i2 = 2;
                        iOrdinal2 = enumC3412cd3.ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                if (iOrdinal2 == i2) {
                                    z2 = z ? false : true;
                                } else if (iOrdinal2 == 3 && iOrdinal2 != 4) {
                                    if (iOrdinal2 != 5) {
                                        throw new C6288nN();
                                    }
                                }
                            }
                        }
                        zIsMusicActive2 = audioManager.isMusicActive();
                        enumC3412cd4 = enumC3412cd3;
                        audioManager2 = audioManager;
                        z3 = z;
                        z4 = z2;
                        j = 600;
                        if (zIsMusicActive2 != z4 || j >= 2500) {
                            str4 = str6;
                            if (j > 600) {
                                File file = AbstractC3806e6.a;
                                AbstractC3806e6.c("MEDIA key=" + enumC3412cd4.name().toLowerCase(Locale.ROOT) + " before=" + z3 + " after=" + zIsMusicActive2 + " waited_ms=" + j);
                            }
                            p63C = X03.c(enumC3412cd4, z3, zIsMusicActive2);
                            z5 = p63C instanceof C3680dd1;
                            str5 = (String) p63C.O;
                            if (z5) {
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("success", true);
                                jSONObject4.put("message", str5);
                                return jSONObject4;
                            }
                            r2 = p63C instanceof C4215fd1;
                            try {
                                if (r2 != 0) {
                                    jSONObject3 = new JSONObject();
                                    jSONObject3.put("success", false);
                                    jSONObject3.put("message", str5);
                                    if (AbstractC8011tn2.o(str4)) {
                                        return jSONObject3;
                                    }
                                    jSONObject3.put("_reason", str4);
                                    return jSONObject3;
                                }
                                if (p63C instanceof C3947ed1) {
                                    throw new C6288nN();
                                }
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("success", false);
                                jSONObject2.put("message", str5);
                                if (AbstractC8011tn2.o("nothing_to_do")) {
                                    return jSONObject2;
                                }
                                jSONObject2.put("_reason", "nothing_to_do");
                                return jSONObject2;
                            } catch (Exception e) {
                                e = e;
                                R = AbstractC0094Ax.r("success", "message", "Media control fail: ".concat(e.getClass().getSimpleName()), false);
                                if (AbstractC8011tn2.o(r2)) {
                                    return R;
                                }
                                R.put("_reason", r2);
                                return R;
                            }
                        }
                        try {
                            c0224Cd1.R = enumC3412cd4;
                            c0224Cd1.S = audioManager2;
                            c0224Cd1.T = z3;
                            c0224Cd1.U = z4;
                            c0224Cd1.V = j;
                            c0224Cd1.Y = 3;
                            str3 = str6;
                            j2 = 200;
                            if (R03.b(200L, c0224Cd1) == xu) {
                                return xu;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str3 = str6;
                            r2 = str3;
                            R = AbstractC0094Ax.r("success", "message", "Media control fail: ".concat(e.getClass().getSimpleName()), false);
                            if (AbstractC8011tn2.o(r2)) {
                                return R;
                            }
                            R.put("_reason", r2);
                            return R;
                        }
                    } else {
                        if (i4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j = c0224Cd1.V;
                        z4 = c0224Cd1.U;
                        boolean z6 = c0224Cd1.T;
                        audioManager2 = (AudioManager) c0224Cd1.S;
                        enumC3412cd4 = (EnumC3412cd1) c0224Cd1.R;
                        Gg3.i(obj);
                        z3 = z6;
                        str3 = "error";
                        j2 = 200;
                    }
                    j += j2;
                    str6 = str3;
                    zIsMusicActive2 = audioManager2.isMusicActive();
                    if (zIsMusicActive2 != z4) {
                    }
                    str4 = str6;
                    if (j > 600) {
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("MEDIA key=" + enumC3412cd4.name().toLowerCase(Locale.ROOT) + " before=" + z3 + " after=" + zIsMusicActive2 + " waited_ms=" + j);
                    }
                    p63C = X03.c(enumC3412cd4, z3, zIsMusicActive2);
                    z5 = p63C instanceof C3680dd1;
                    str5 = (String) p63C.O;
                    if (z5) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("success", true);
                        jSONObject5.put("message", str5);
                        return jSONObject5;
                    }
                    r2 = p63C instanceof C4215fd1;
                    if (r2 != 0) {
                        jSONObject3 = new JSONObject();
                        jSONObject3.put("success", false);
                        jSONObject3.put("message", str5);
                        if (AbstractC8011tn2.o(str4)) {
                            return jSONObject3;
                        }
                        jSONObject3.put("_reason", str4);
                        return jSONObject3;
                    }
                    if (p63C instanceof C3947ed1) {
                        throw new C6288nN();
                    }
                    jSONObject2 = new JSONObject();
                    jSONObject2.put("success", false);
                    jSONObject2.put("message", str5);
                    if (AbstractC8011tn2.o("nothing_to_do")) {
                        return jSONObject2;
                    }
                    jSONObject2.put("_reason", "nothing_to_do");
                    return jSONObject2;
                } catch (Exception e3) {
                    e = e3;
                    r2 = str3;
                    R = AbstractC0094Ax.r("success", "message", "Media control fail: ".concat(e.getClass().getSimpleName()), false);
                    if (AbstractC8011tn2.o(r2)) {
                        return R;
                    }
                    R.put("_reason", r2);
                    return R;
                }
            }
            Gg3.i(obj);
            String strOptString = jSONObject.optString("action");
            EnumC3412cd1 enumC3412cd8 = EnumC3412cd1.S;
            EnumC3412cd1 enumC3412cd9 = EnumC3412cd1.R;
            EnumC3412cd1 enumC3412cd10 = EnumC3412cd1.T;
            switch (str) {
                case "media_previous":
                    enumC3412cd1 = enumC3412cd8;
                    break;
                case "media_play_pause":
                    String lowerCase = (strOptString == null || (string = AbstractC5868ln2.s0(strOptString).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                    switch (lowerCase) {
                        case "chalao":
                            enumC3412cd1 = enumC3412cd5;
                            break;
                        case "previous":
                        case "pichla":
                        case "pichli":
                            enumC3412cd1 = enumC3412cd8;
                            break;
                        case "resume":
                            enumC3412cd1 = enumC3412cd5;
                            break;
                        case "toggle":
                            enumC3412cd1 = enumC3412cd6;
                            break;
                        case "pichhla":
                            enumC3412cd1 = enumC3412cd8;
                            break;
                        case "":
                            enumC3412cd1 = enumC3412cd6;
                            break;
                        case "rok":
                            enumC3412cd1 = EnumC3412cd1.P;
                            break;
                        case "agla":
                        case "agli":
                            enumC3412cd1 = enumC3412cd9;
                            break;
                        case "back":
                            enumC3412cd1 = enumC3412cd8;
                            break;
                        case "band":
                            enumC3412cd1 = EnumC3412cd1.P;
                            break;
                        case "next":
                            enumC3412cd1 = enumC3412cd9;
                            break;
                        case "play":
                            enumC3412cd1 = enumC3412cd5;
                            break;
                        case "prev":
                            enumC3412cd1 = enumC3412cd8;
                            break;
                        case "roko":
                            enumC3412cd1 = EnumC3412cd1.P;
                            break;
                        case "skip":
                            enumC3412cd1 = enumC3412cd9;
                            break;
                        case "stop":
                            enumC3412cd1 = enumC3412cd10;
                            break;
                        case "chalu":
                            enumC3412cd1 = enumC3412cd5;
                            break;
                        case "pause":
                            enumC3412cd1 = EnumC3412cd1.P;
                            break;
                        case "start":
                            enumC3412cd1 = enumC3412cd5;
                            break;
                        default:
                            enumC3412cd1 = null;
                            break;
                    }
                case "media_next":
                    enumC3412cd1 = enumC3412cd9;
                    break;
                case "media_stop":
                    enumC3412cd1 = enumC3412cd10;
                    break;
                default:
                    enumC3412cd1 = null;
                    break;
            }
            if (enumC3412cd1 == null) {
                if (!this.b.contains(str)) {
                    return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "action samajh nahi aaya — play, pause ya toggle bolo.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "needs_input");
                return jSONObjectR;
            }
            if (enumC3412cd1 == enumC3412cd9 || enumC3412cd1 == enumC3412cd8) {
                XX2 xx2 = XX2.a;
                int i5 = enumC3412cd1 == enumC3412cd9 ? 1 : -1;
                c0224Cd1.R = this;
                c0224Cd1.S = enumC3412cd1;
                c0224Cd1.Y = 1;
                Object objG = xx2.g(this.a, i5, c0224Cd1);
                if (objG == xu) {
                    return xu;
                }
                c0328Dd1 = this;
                EnumC3412cd1 enumC3412cd11 = enumC3412cd1;
                obj = objG;
                enumC3412cd2 = enumC3412cd11;
            } else {
                c0328Dd1 = this;
                enumC3412cd2 = enumC3412cd1;
            }
            audioManager = (AudioManager) c0328Dd1.a.getSystemService("audio");
            zIsMusicActive = audioManager.isMusicActive();
            if (zIsMusicActive && enumC3412cd2 != enumC3412cd5 && enumC3412cd2 != enumC3412cd6) {
                int iOrdinal3 = enumC3412cd2.ordinal();
                if (iOrdinal3 == 0) {
                    str2 = "Koi player active nahi hai jo resume ho sake — kuch chala NAHI. User ne gaane ka naam liya ho to play_song se chalao; sirf 'gaana chalao/bajao' kaha ho to play_favorite_song.";
                } else if (iOrdinal3 == 1) {
                    str2 = "Abhi kuch baj hi nahi raha — pause/band karne ko kuch nahi hai.";
                } else if (iOrdinal3 == 2) {
                    str2 = "Koi player active nahi hai jo resume ho sake — kuch chala NAHI. User ne gaane ka naam liya ho to play_song se chalao; sirf 'gaana chalao/bajao' kaha ho to play_favorite_song.";
                } else if (iOrdinal3 == 3 || iOrdinal3 == 4) {
                    str2 = "Abhi koi gaana ya video chal hi nahi raha, isliye track badalne ko kuch nahi hai. Pehle play_song ya youtube_search_and_play se kuch chalao.";
                } else {
                    if (iOrdinal3 != 5) {
                        throw new C6288nN();
                    }
                    str2 = "Abhi kuch baj hi nahi raha — pause/band karne ko kuch nahi hai.";
                }
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", str2, false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR2.put("_reason", "nothing_to_do");
                }
                return jSONObjectR2;
            }
            iOrdinal = enumC3412cd2.ordinal();
            if (iOrdinal != 0) {
                i = 126;
            } else if (iOrdinal != 1) {
                i = 127;
            } else if (iOrdinal != 2) {
                i = 85;
            } else if (iOrdinal != 3) {
                i = 87;
            } else if (iOrdinal != 4) {
                i = 88;
            } else {
                if (iOrdinal == 5) {
                    throw new C6288nN();
                }
                i = 86;
            }
            audioManager.dispatchMediaKeyEvent(new KeyEvent(0, i));
            audioManager.dispatchMediaKeyEvent(new KeyEvent(1, i));
            c0224Cd1.R = enumC3412cd2;
            c0224Cd1.S = audioManager;
            c0224Cd1.T = zIsMusicActive;
            i2 = 2;
            c0224Cd1.Y = 2;
            if (R03.b(600L, c0224Cd1) == xu) {
                return xu;
            }
            enumC3412cd3 = enumC3412cd2;
            z = zIsMusicActive;
            iOrdinal2 = enumC3412cd3.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 == i2) {
                        if (iOrdinal2 == 3) {
                        }
                    } else if (z) {
                    }
                }
            }
            zIsMusicActive2 = audioManager.isMusicActive();
            enumC3412cd4 = enumC3412cd3;
            audioManager2 = audioManager;
            z3 = z;
            z4 = z2;
            j = 600;
            if (zIsMusicActive2 != z4) {
            }
            str4 = str6;
            if (j > 600) {
                File file3 = AbstractC3806e6.a;
                AbstractC3806e6.c("MEDIA key=" + enumC3412cd4.name().toLowerCase(Locale.ROOT) + " before=" + z3 + " after=" + zIsMusicActive2 + " waited_ms=" + j);
            }
            p63C = X03.c(enumC3412cd4, z3, zIsMusicActive2);
            z5 = p63C instanceof C3680dd1;
            str5 = (String) p63C.O;
            if (z5) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("success", true);
                jSONObject6.put("message", str5);
                return jSONObject6;
            }
            r2 = p63C instanceof C4215fd1;
            if (r2 != 0) {
                jSONObject3 = new JSONObject();
                jSONObject3.put("success", false);
                jSONObject3.put("message", str5);
                if (AbstractC8011tn2.o(str4)) {
                    return jSONObject3;
                }
                jSONObject3.put("_reason", str4);
                return jSONObject3;
            }
            if (p63C instanceof C3947ed1) {
                throw new C6288nN();
            }
            jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("message", str5);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObject2;
            }
            jSONObject2.put("_reason", "nothing_to_do");
            return jSONObject2;
            MX2 mx2 = (MX2) obj;
            if (mx2 != null) {
                return Tg3.f("", mx2);
            }
            audioManager = (AudioManager) c0328Dd1.a.getSystemService("audio");
            zIsMusicActive = audioManager.isMusicActive();
            if (zIsMusicActive) {
            }
            iOrdinal = enumC3412cd2.ordinal();
            if (iOrdinal != 0) {
                i = 126;
            } else if (iOrdinal != 1) {
                i = 127;
            } else if (iOrdinal != 2) {
                i = 85;
            } else if (iOrdinal != 3) {
                i = 87;
            } else if (iOrdinal != 4) {
                i = 88;
            } else {
                if (iOrdinal == 5) {
                    throw new C6288nN();
                }
                i = 86;
            }
            audioManager.dispatchMediaKeyEvent(new KeyEvent(0, i));
            audioManager.dispatchMediaKeyEvent(new KeyEvent(1, i));
            c0224Cd1.R = enumC3412cd2;
            c0224Cd1.S = audioManager;
            c0224Cd1.T = zIsMusicActive;
            i2 = 2;
            c0224Cd1.Y = 2;
            if (R03.b(600L, c0224Cd1) == xu) {
                return xu;
            }
            enumC3412cd3 = enumC3412cd2;
            z = zIsMusicActive;
            iOrdinal2 = enumC3412cd3.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 == i2) {
                        if (iOrdinal2 == 3) {
                        }
                    } else if (z) {
                    }
                }
            }
            zIsMusicActive2 = audioManager.isMusicActive();
            enumC3412cd4 = enumC3412cd3;
            audioManager2 = audioManager;
            z3 = z;
            z4 = z2;
            j = 600;
            if (zIsMusicActive2 != z4) {
            }
            str4 = str6;
            if (j > 600) {
                File file4 = AbstractC3806e6.a;
                AbstractC3806e6.c("MEDIA key=" + enumC3412cd4.name().toLowerCase(Locale.ROOT) + " before=" + z3 + " after=" + zIsMusicActive2 + " waited_ms=" + j);
            }
            p63C = X03.c(enumC3412cd4, z3, zIsMusicActive2);
            z5 = p63C instanceof C3680dd1;
            str5 = (String) p63C.O;
            if (z5) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("success", true);
                jSONObject7.put("message", str5);
                return jSONObject7;
            }
            r2 = p63C instanceof C4215fd1;
            if (r2 != 0) {
                jSONObject3 = new JSONObject();
                jSONObject3.put("success", false);
                jSONObject3.put("message", str5);
                if (AbstractC8011tn2.o(str4)) {
                    return jSONObject3;
                }
                jSONObject3.put("_reason", str4);
                return jSONObject3;
            }
            if (p63C instanceof C3947ed1) {
                throw new C6288nN();
            }
            jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("message", str5);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObject2;
            }
            jSONObject2.put("_reason", "nothing_to_do");
            return jSONObject2;
        } catch (Exception e4) {
            e = e4;
            r2 = "error";
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("media_play_pause"), C7854tC2.a("media_next"), C7854tC2.a("media_previous"), C7854tC2.a("media_stop"));
    }
}
