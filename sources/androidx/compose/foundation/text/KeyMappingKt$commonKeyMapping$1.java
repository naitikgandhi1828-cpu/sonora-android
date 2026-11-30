package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class KeyMappingKt$commonKeyMapping$1 implements KeyMapping {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyMappingKt$commonKeyMapping$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.foundation.text.KeyMapping
    /* renamed from: map-ZmokQxo */
    public final int mo135mapZmokQxo(KeyEvent keyEvent) {
        int i = 0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int i2 = KeyMappingKt$defaultKeyMapping$1.$r8$clinit;
                if (!keyEvent.isCtrlPressed() || !keyEvent.isShiftPressed()) {
                    if (keyEvent.isCtrlPressed()) {
                        long m401getKeyZmokQxo = KeyEventType.m401getKeyZmokQxo(keyEvent);
                        if (!(Key.m399equalsimpl0(m401getKeyZmokQxo, MappedKeys.C) ? true : Key.m399equalsimpl0(m401getKeyZmokQxo, MappedKeys.Insert))) {
                            if (!Key.m399equalsimpl0(m401getKeyZmokQxo, MappedKeys.V)) {
                                if (!Key.m399equalsimpl0(m401getKeyZmokQxo, MappedKeys.X)) {
                                    if (Key.m399equalsimpl0(m401getKeyZmokQxo, MappedKeys.A)) {
                                        return 26;
                                    }
                                    if (!Key.m399equalsimpl0(m401getKeyZmokQxo, MappedKeys.Y)) {
                                        return Key.m399equalsimpl0(m401getKeyZmokQxo, MappedKeys.Z) ? 46 : 0;
                                    }
                                }
                                return 19;
                            }
                            return 18;
                        }
                        return 17;
                    }
                    if (keyEvent.isCtrlPressed()) {
                        return 0;
                    }
                    if (keyEvent.isShiftPressed()) {
                        long Key = KeyEventType.Key(keyEvent.getKeyCode());
                        if (Key.m399equalsimpl0(Key, MappedKeys.DirectionLeft)) {
                            return 27;
                        }
                        if (Key.m399equalsimpl0(Key, MappedKeys.DirectionRight)) {
                            return 28;
                        }
                        if (Key.m399equalsimpl0(Key, MappedKeys.DirectionUp)) {
                            return 29;
                        }
                        if (Key.m399equalsimpl0(Key, MappedKeys.DirectionDown)) {
                            return 30;
                        }
                        if (Key.m399equalsimpl0(Key, MappedKeys.PageUp)) {
                            return 31;
                        }
                        if (Key.m399equalsimpl0(Key, MappedKeys.PageDown)) {
                            return 32;
                        }
                        if (Key.m399equalsimpl0(Key, MappedKeys.MoveHome)) {
                            return 39;
                        }
                        if (Key.m399equalsimpl0(Key, MappedKeys.MoveEnd)) {
                            return 40;
                        }
                        if (!Key.m399equalsimpl0(Key, MappedKeys.Insert)) {
                            return 0;
                        }
                    } else {
                        long Key2 = KeyEventType.Key(keyEvent.getKeyCode());
                        if (Key.m399equalsimpl0(Key2, MappedKeys.DirectionLeft)) {
                            return 1;
                        }
                        if (Key.m399equalsimpl0(Key2, MappedKeys.DirectionRight)) {
                            return 2;
                        }
                        if (Key.m399equalsimpl0(Key2, MappedKeys.DirectionUp)) {
                            return 11;
                        }
                        if (Key.m399equalsimpl0(Key2, MappedKeys.DirectionDown)) {
                            return 12;
                        }
                        if (Key.m399equalsimpl0(Key2, MappedKeys.PageUp)) {
                            return 13;
                        }
                        if (Key.m399equalsimpl0(Key2, MappedKeys.PageDown)) {
                            return 14;
                        }
                        if (Key.m399equalsimpl0(Key2, MappedKeys.MoveHome)) {
                            return 7;
                        }
                        if (Key.m399equalsimpl0(Key2, MappedKeys.MoveEnd)) {
                            return 8;
                        }
                        if (Key.m399equalsimpl0(Key2, MappedKeys.Enter)) {
                            return 44;
                        }
                        if (Key.m399equalsimpl0(Key2, MappedKeys.Backspace)) {
                            return 20;
                        }
                        if (Key.m399equalsimpl0(Key2, MappedKeys.Delete)) {
                            return 21;
                        }
                        if (!Key.m399equalsimpl0(Key2, MappedKeys.Paste)) {
                            if (!Key.m399equalsimpl0(Key2, MappedKeys.Cut)) {
                                if (!Key.m399equalsimpl0(Key2, MappedKeys.Copy)) {
                                    return Key.m399equalsimpl0(Key2, MappedKeys.Tab) ? 45 : 0;
                                }
                                return 17;
                            }
                            return 19;
                        }
                    }
                    return 18;
                }
                if (!Key.m399equalsimpl0(KeyEventType.Key(keyEvent.getKeyCode()), MappedKeys.Z)) {
                    return 0;
                }
                return 47;
            default:
                if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
                    long Key3 = KeyEventType.Key(keyEvent.getKeyCode());
                    if (Key.m399equalsimpl0(Key3, MappedKeys.DirectionLeft)) {
                        i = 41;
                    } else if (Key.m399equalsimpl0(Key3, MappedKeys.DirectionRight)) {
                        i = 42;
                    } else if (Key.m399equalsimpl0(Key3, MappedKeys.DirectionUp)) {
                        i = 33;
                    } else if (Key.m399equalsimpl0(Key3, MappedKeys.DirectionDown)) {
                        i = 34;
                    }
                } else if (keyEvent.isAltPressed()) {
                    long Key4 = KeyEventType.Key(keyEvent.getKeyCode());
                    if (Key.m399equalsimpl0(Key4, MappedKeys.DirectionLeft)) {
                        i = 9;
                    } else if (Key.m399equalsimpl0(Key4, MappedKeys.DirectionRight)) {
                        i = 10;
                    } else if (Key.m399equalsimpl0(Key4, MappedKeys.DirectionUp)) {
                        i = 15;
                    } else if (Key.m399equalsimpl0(Key4, MappedKeys.DirectionDown)) {
                        i = 16;
                    }
                }
                return i == 0 ? KeyMappingKt.defaultKeyMapping.mo135mapZmokQxo(keyEvent) : i;
        }
    }
}
