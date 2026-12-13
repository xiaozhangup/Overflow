package top.mrxiaom.overflow.event

import net.mamoe.mirai.Bot
import net.mamoe.mirai.contact.Group
import net.mamoe.mirai.event.AbstractEvent
import net.mamoe.mirai.event.events.BotEvent

/** 表情回应计数快照。协议端未提供操作人和增删方向时使用，counts 以表情 ID 为键。 */
public class MessageReactionSnapshotEvent(
    public override val bot: Bot,
    public val group: Group,
    public val messageId: Int,
    public val counts: Map<String, Int>
) : AbstractEvent(), BotEvent
