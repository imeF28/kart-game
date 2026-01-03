class SocketHandler
{
    events;

    constructor(socket)
    {
        this.events = [];

        socket.addEventListener("message", (message) =>
        {
            const data = JSON.parse(message.data);
            try
            {
                // Call registered handler
                this.events[data.event](data);
            }
            catch (err)
            {
                console.log("Unhandled event: " + JSON.stringify(data));
            }
        });
    }

    on(eventName, callback)
    {
        this.events[eventName] = callback;
        console.log(eventName + " registered");
    }
}

export default SocketHandler;